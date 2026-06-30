# Jewellery Shop Inventory

Spring Boot REST API for a jewellery shop inventory system.

## Features

- Gold and silver inventory tracking
- Gross weight, stone weight, net weight, purity, making charge, wastage, and stone charge management
- Daily metal rate management
- Price preview and billing with stock deduction
- CRUD APIs for jewellery items
- H2 in-memory database for local development

## Run

```bash
mvn spring-boot:run
```

The API runs at `http://localhost:8080`.

H2 console: `http://localhost:8080/h2-console`

JDBC URL: `jdbc:h2:mem:jewellerydb`

## API

### Items

- `GET /api/items`
- `GET /api/items?metalType=GOLD`
- `GET /api/items?status=AVAILABLE`
- `GET /api/items/{id}`
- `POST /api/items`
- `PUT /api/items/{id}`
- `DELETE /api/items/{id}`
- `GET /api/items/summary`

Example item:

```json
{
  "sku": "GOLD-CHAIN-22K",
  "name": "22K Gold Chain",
  "metalType": "GOLD",
  "grossWeightGrams": 18.25,
  "stoneWeightGrams": 0,
  "purity": 91.6,
  "makingChargePerGram": 500,
  "wastagePercent": 3,
  "stoneCharge": 0,
  "quantity": 2,
  "status": "AVAILABLE"
}
```

### Rates

- `GET /api/rates`
- `GET /api/rates/latest/GOLD`
- `GET /api/rates/latest/SILVER`
- `POST /api/rates`

Example rate:

```json
{
  "metalType": "GOLD",
  "ratePerGram": 6500,
  "effectiveDate": "2026-05-03"
}
```

### Billing

- `GET /api/bills`
- `GET /api/bills/{id}`
- `GET /api/bills/preview?itemId=1&quantity=1`
- `POST /api/bills`

Example bill:

```json
{
  "customerName": "Asha Rao",
  "customerPhone": "9876543210",
  "taxPercent": 3,
  "lines": [
    {
      "itemId": 1,
      "quantity": 1
    }
  ]
}
```
