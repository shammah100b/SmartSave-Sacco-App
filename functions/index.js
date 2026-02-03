const functions = require("firebase-functions");
const axios = require("axios");

// Fetch credentials from Firebase config
const consumerKey = functions.config().daraja.consumer_key;
const consumerSecret = functions.config().daraja.consumer_secret;
const passkey = functions.config().daraja.passkey;
const shortcode = "174379"; // Sandbox default

// Get access token from M-Pesa
async function getAccessToken() {
  const auth = Buffer.from(`${consumerKey}:${consumerSecret}`).toString("base64");
  const { data } = await axios.get(
    "https://sandbox.safaricom.co.ke/oauth/v1/generate?grant_type=client_credentials",
    { headers: { Authorization: `Basic ${auth}` } }
  );
  return data.access_token;
}

// Cloud Function for STK Push
exports.stkPush = functions.https.onCall(async (data, context) => {
  const phone = data.phone;   // format: 2547XXXXXXXX
  const amount = data.amount;

  const token = await getAccessToken();
  const timestamp = new Date().toISOString().replace(/[-:TZ.]/g, "").slice(0, 14);
  const password = Buffer.from(shortcode + passkey + timestamp).toString("base64");

  const payload = {
    BusinessShortCode: shortcode,
    Password: password,
    Timestamp: timestamp,
    TransactionType: "CustomerPayBillOnline",
    Amount: amount,
    PartyA: phone,
    PartyB: shortcode,
    PhoneNumber: phone,
    CallBackURL: "https://your-cloud-function-callback-url.com/callback", // Replace with your endpoint
    AccountReference: "SmartSave",
    TransactionDesc: "Deposit"
  };

  const response = await axios.post(
    "https://sandbox.safaricom.co.ke/mpesa/stkpush/v1/processrequest",
    payload,
    { headers: { Authorization: `Bearer ${token}` } }
  );

  return response.data;
});
