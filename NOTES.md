Google AI LINK
 - https://www.google.com/search?sourceid=chrome&udm=50&aep=42&q=7.3%0ATransitive+AssertJ+has+XML+External+Entity+%28XXE%29+vulnerability+when+parsing+untrusted+XML+via+isXmlEqualTo+assertion&mtid=SnmAaYDoDq3xwPAP_4ekiQM&mstk=AUtExfCe-Q_eCfvMzqnJRJiiDhLM7MPpHjTdPbMPH3B-szlM9ZzBddKuhfXbB2tiX6UjcZqGDJzEjUpdjEzlfA-RTYjHX5ThP3WCxyxZfqOuU4UKpafWxyZCE5Vl9I7MPp-FXevW4SYEpQYUQsUwjbUiz0yv14GcnoQGiZBKucbjs0zYjHk5DmAK0r5zKJ7qHKbQgneZHpJnyZeq0TNV-DdN65546Kxcl_UC9ZQS4cOYNvyG5HeFsaE7pByCRy-C4vxuvfI2bWxvAEWi5u-YrOc_qVublJ-dneAF1FBa3Zq-FyFaJPOSSPOpUfEIVyQgskegm4UGbcPUFpuo9g&csuir=1

1. Generates private key
openssl genrsa -out keypair.pem 2048

2. From the private key, generates the public key
openssl rsa -in keypair.pem -pubout -out public.pem

3. Convert to PKCS#8 Format
openssl pkcs8 -topk8 -inform PEM -outform PEM -nocrypt -in keypair.pem -out private.pem