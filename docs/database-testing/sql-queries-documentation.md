# SQL Queries Documentation

The SQL file contains validation queries for OpenCart-style database tables. The queries use neutral sample emails suitable for a public repository.

## Customer Validation

The customer queries verify that registration and login-related rows are created as expected in `oc_customer`. Typical checks include customer ID, email, account status, and creation date.

## Invalid Email Validation

Invalid email queries confirm that malformed email values are not persisted as customer records.

## Newsletter Validation

Newsletter queries check the `newsletter` flag in `oc_customer` after registration scenarios that include subscription behavior.

## Cart Validation

Cart queries inspect `oc_cart` rows for guest and customer sessions. They validate product insertion, row counts, product IDs, and quantity updates.

## Cart Total Validation

The cart total query joins `oc_cart` with `oc_product` and calculates `price * quantity` as `line_total`. This supports UI-to-database validation for cart totals.

See [testcases_queries.sql](testcases_queries.sql) for the full sanitized query set.
