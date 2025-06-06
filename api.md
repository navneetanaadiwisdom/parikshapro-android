## Error

```json
{
  "code": 409,
  "message": "Username already exist. Please change.",
  "errors": [
    null
  ]
}
```

## Tenant

### Tenant Initial validate GET

https://bk.parikshapro.com/library/tenant/validate/lib123

  ```json
  {
    "tenantId": "lib123",
    "organizationName": null,
    "emailId": "junkielabs.test@gmail.com",
    "logoPath": null,
    "contact": "9393949043",
    "whatsAppContact": null,
    "address": null,
    "city": null,
    "state": null,
    "zipcode": null,
    "country": "India",
    "isActive": true,
    "qrCodePath": null
  }
  ```

### Craete POST

https://bk.parikshapro.com/library/tenant/create

  ```json
  {
    "tenantId": "lib1234"
  }
  ```

  ```json
  {
    "tenantId": "lib1234",
    "organizationName": null,
    "emailId": null,
    "logoPath": null,
    "contact": null,
    "whatsAppContact": null,
    "address": null,
    "city": null,
    "state": null,
    "zipcode": null,
    "country": null,
    "isActive": true,
    "qrCodePath": null
  }
  ```

### get GET [AUTH]

- https://bk.parikshapro.com/library/tenant/lib1234

  ```json
  {
    "tenantId": "lib1234",
    "organizationName": null,
    "emailId": null,
    "logoPath": null,
    "contact": null,
    "whatsAppContact": null,
    "address": null,
    "city": null,
    "state": null,
    "zipcode": null,
    "country": null,
    "isActive": true,
    "qrCodePath": null
  }
  ```

## User

### Signup POST

https://bk.parikshapro.com/users/signup

- req

  ```json
  {
    "firstName": "junkie",
    "lastName": "labs",
    "gender": "MALE",
    "contact": "7675745665",
    "whatsAppContact": "7675745665",
    "emailId": "junkielabs.test@gmail.com",
    "username": "junkielabs.test",
    "password": "rrsinha88",
    "confirmPassword": "rrsinha88",
    "sameAsContact": true,
    "role": "LIBRARY_ADMIN",
    "tenantId": "lib1234"
  }
  ```

- response

  ```json
  true
  ```

### verification PUT

https://bk.parikshapro.com/users/activate/787891

- response

  ```json
    true
  ```

### login POST

- https://bk.parikshapro.com/login

  - req
    ```
    username=junkielabs.dev&password=rrsinha88
    ```

- res
  ```

  headers: x-auth-token

  ```

  ```json
  {
    "username": "junkielabs.dev",
    "password":null,
    "authorities":[
    {
    "authority":"LIBRARY_ADMIN"
    }
    ],
    "accountNonExpired":true,
    "accountNonLocked":true,
    "credentialsNonExpired":true,
    "enabled":true,
    "id":1127,
    "userDetailId":906,
    "firstName":"junkie",
    "middleName":null,
    "lastName":"labs",
    "contact":"7675745665",
    "role":"LIBRARY_ADMIN",
    "emailId":"junkielabs.dev@gmail.com",
    "gender":"MALE",
    "whatsAppContact":"7675745665",
    "maxConcurrentSessions":1,
    "isVerified":true
  }
  ```

## Office

### Get GET [AUTH]

```json
{"data":[],"totalCount":0}
```
