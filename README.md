# paymentservice

Spring Boot service that creates payment links (currently via **Razorpay**) and exposes basic callback/webhook endpoints.

## Tech stack

- Java 21
- Spring Boot 4 (Web MVC, Spring Data JPA)
- MySQL
- Razorpay Java SDK
- Maven

## Project structure (high level)

- `src/main/java/org/example/paymentservice/controllers`
  - `PaymentController`: create payment link + redirect handler
  - `RazorpayWebhookController`: webhook receiver (signature verification TODO)
- `src/main/java/org/example/paymentservice/services`
  - `PaymentService`: orchestrates gateway selection + link creation
- `src/main/java/org/example/paymentservice/adapters/paymentgatewayadapters`
  - `PaymentGatewayAdapter`: gateway interface
  - `PaymentGatewayStrategy`: currently returns the Razorpay adapter
  - `razorpay/*`: Razorpay adapter + configuration (`RazorpayClient` bean)

## API

### Create a payment link

`POST /payments/`

Request:

```json
{
  "orderId": 123
}
```

Response:

```json
{
  "url": "https://rzp.io/i/...."
}
```

API request/response in Postman:

![Create payment link API response](images/01-api-payment-link-response.png)

Notes:

- The service currently uses a **hardcoded price** in `PaymentService` (not fetched from an Order service yet).
- Gateway selection is currently fixed to Razorpay in `PaymentGatewayStrategy`.

### Razorpay callback redirect (demo)

`GET /payments/redirect`

Accepts query params and prints them to stdout, returns `"Payment success!"`.

Backend redirect response page:

![Backend redirect success page](images/04-backend-redirect-success.png)

### Razorpay webhook receiver (demo)

`POST /payments/webhook`

Accepts raw payload, prints it to stdout, returns `"OK"`.

> Important: signature verification is not implemented yet (see TODOs below).

Razorpay webhook setup screen:

![Razorpay webhook configuration](images/07-razorpay-webhook-config.png)

## Configuration

The app uses `src/main/resources/application.properties`.

### MySQL

Properties used:

- `spring.datasource.url`
- `spring.datasource.username`
- `spring.datasource.password`

### Razorpay

Properties used:

- `razorpay.key`
- `razorpay.secret`

## Running locally

### 1) Start MySQL and create database

Create a database named `paymentservice` (or update `spring.datasource.url`).

### 2) Configure secrets (recommended)

Do **not** hardcode credentials in versioned files for real usage. Prefer one of these:

- **Export environment variables** and reference them via Spring placeholders in `application.properties`
- **Create a local override**: `src/main/resources/application-local.properties` (and run with `--spring.profiles.active=local`)

### 3) Run the service

```bash
./mvnw spring-boot:run
```

If you don’t have Maven Wrapper set up in this repo, use:

```bash
mvn spring-boot:run
```

The app will start on port `8080` by default.

### 4) Try creating a payment link

```bash
curl -X POST "http://localhost:8080/payments/" \
  -H "Content-Type: application/json" \
  -d '{"orderId": 123}'
```

### 5) Expose localhost with ngrok (for redirect + webhooks)

```bash
ngrok http 8080
```

Example ngrok tunnel status:

![ngrok tunnel pointing to localhost:8080](images/06-ngrok-tunnel.png)

## End-to-end flow screenshots

Payment page opened from generated payment link:

![Razorpay payment page](images/02-razorpay-payment-page.png)

Payment successful on Razorpay:

![Payment success on Razorpay](images/03-payment-success-razorpay.png)

Webhook + callback received in backend logs:

![Webhook and callback logs in backend](images/05-webhook-received-backend.png)

## Current limitations / TODOs

- **Webhook signature verification** is not implemented in `RazorpayWebhookController`.
- **Order price is hardcoded** in `PaymentService` (should be fetched from an Order service).
- **Callback URL is hardcoded** in `RazorpayPaymentGatewayAdapter` (should be configurable per environment).
- Persistence is currently a skeleton:
  - `Payment` entity has no fields yet.
  - `PaymentRepository` is an empty stub (not a Spring Data repository interface yet).
- Stripe adapter/config classes exist but are not wired/implemented.

