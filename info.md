| Topic                | Producer           | Consumer             |
| -------------------- | ------------------ | -------------------- |
| order-created        | order-service      | restaurant-service   |
| restaurant-confirmed | restaurant-service | payment-service      |
| restaurant-rejected  | restaurant-service | notification-service |
| payment-success      | payment-service    | delivery-service     |
| payment-failed       | payment-service    | notification-service |
| delivery-assigned    | delivery-service   | notification-service |
| order-delivered      | delivery-service   | notification-service |

