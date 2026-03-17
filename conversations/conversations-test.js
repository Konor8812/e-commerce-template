import http from "k6/http";
import { sleep, check } from "k6";

export const options = {
  vus: 200,      // simultaneous conversation pairs
  duration: "2m"
};

const BASE = "http://localhost:8083/api/v1/conversations";

function randomMessages() {
  return Math.floor(Math.random() * 10) + 50; // 50–60
}

export default function () {

  const buyer = Math.floor(Math.random() * 100000);
  const seller = buyer + 100000;

  const createPayload = JSON.stringify({
    type: "GENERAL",
    sellerId: seller,
    customerId: buyer,
    orderId: null,
    productId: null
  });

  const params = {
    headers: {
      "Content-Type": "application/json",
      "X-User-Id": buyer
    }
  };

  // Create conversation
  let createRes = http.post(BASE, createPayload, params);

  check(createRes, {
    "conversation created": (r) => r.status === 200
  });
  if (createRes.status !== 200) {
    return;
  }
  let conversation = JSON.parse(createRes.body);
  let conversationId = conversation.id;

  let messagesCount = randomMessages();

  for (let i = 0; i < messagesCount; i++) {

    let sender = i % 2 === 0 ? buyer : seller;

    let messagePayload = JSON.stringify({
      text: `message ${i}`
    });

    let messageParams = {
      headers: {
        "Content-Type": "application/json",
        "X-User-Id": sender
      }
    };

    // Send message
    http.post(
      `${BASE}/${conversationId}/messages`,
      messagePayload,
      messageParams
    );

    // Fetch messages
    http.get(
      `${BASE}/${conversationId}/messages?page=0&size=5`,
      {
        headers: {
          "X-User-Id": sender
        }
      }
    );

    sleep(1);
  }

  // Resolve conversation
  const resolvePayload = JSON.stringify({
    status: "RESOLVED"
  });

  http.patch(
    `${BASE}/${conversationId}/status`,
    resolvePayload,
    {
      headers: {
        "Content-Type": "application/json",
        "X-User-Id": buyer
      }
    }
  );
}