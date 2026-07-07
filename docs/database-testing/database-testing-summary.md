# Database Testing Summary

The database testing deliverables validate an OpenCart-style database schema used for registration, login, newsletter, and cart scenarios.

## Tables Validated

| Table | Purpose |
| --- | --- |
| `oc_customer` | Customer registration, login data, account status, newsletter preference |
| `oc_cart` | Guest and customer cart rows, product IDs, quantity changes |
| `oc_product` | Product price lookup for cart total validation |

## Query Categories

- Customer registration validation
- Duplicate and invalid email checks
- Login data verification
- Newsletter field validation
- Guest cart insertion
- Cart quantity update validation
- Cart item removal checks
- Cart line-total calculation using product price and quantity

## SQL Evidence

- [testcases_queries.sql](testcases_queries.sql)
- [sql-queries-documentation.md](sql-queries-documentation.md)

## Execution Note

These SQL queries are documentation and validation evidence for database testing practice. They are not executed automatically by the Selenium UI suite.
