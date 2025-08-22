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
  headers: X-Library-Tenant
  ```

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
{
  "data": [],
  "totalCount": 0
}
```

## locker allocation

- check
  PUT
  https://bk.parikshapro.com/library/locker/allocation/check/92

```json
{
  "name": "dsds",
  "address": "Patna city",
  "city": "patna",
  "state": "Bihar",
  "zipcode": "800008",
  "country": "India",
  "officeManager": "off1M",
  "totalSeat": 20,
  "totalLocker": null,
  "lockerFee": null,
  "registrationFee": 200
}
```

response:  false

- allocate
  POST
  https://bk.parikshapro.com/library/locker/allocation

```json
{
  "id": null,
  "officeId": 92,
  "lockerNumber": 1,
  "studentId": 962,
  "paymentId": null
}

```

response:

```json
{
  "lockerAllocationId": 90,
  "studentId": 962,
  "officeId": 92,
  "lockerNumber": 1,
  "validTo": null,
  "validFrom": null,
  "isActive": true
}
```

## Students

### search

POST https://bk.parikshapro.com/students/search

- request:
- {"status":"ACTIVE","pageIndex":0,"size":10}

- response:

```json
{
  "data": [
    {
      "id": 962,
      "firstName": "An",
      "middleName": null,
      "lastName": null,
      "emailId": "an@dk.co",
      "contact": "8393989487",
      "gender": "MALE",
      "whatsAppContact": null,
      "photoPath": null,
      "signaturePath": null,
      "govtIdPath": null,
      "address": null,
      "city": null,
      "state": null,
      "country": "India",
      "zipcode": null,
      "registrationDate": "2025-06-02T18:30:00.000+0000",
      "exam": "BA",
      "guardianName": "jsk",
      "relation": "f",
      "educationalQualification": "BA",
      "bloodGroup": "A+",
      "guardianEmergencyContact": "8393989487",
      "status": "NEW",
      "officeId": null,
      "seatAllocation": {
        "seatAllocationId": 753,
        "studentId": 962,
        "officeId": 92,
        "shiftId": "204",
        "seatNumber": 4,
        "validTo": null,
        "validFrom": null,
        "isActive": true
      },
      "lockerAllocation": {
        "lockerAllocationId": 90,
        "studentId": 962,
        "officeId": 92,
        "lockerNumber": 1,
        "validTo": null,
        "validFrom": null,
        "isActive": true
      }
    }
  ],
  "totalCount": 1
}
```

## upload

### photo

- url
  ```

https://d2xayaqdeuvii7.cloudfront.net/{path}

```

- create

POST https://bk.parikshapro.com/uploadImage?type=photo

request: 
```

type=photo
file=data

```

response:
```json
{
  "path": "lib123/library/user/photo/images/1126/08-Jul-2025/934_lotuses-6496702_1280.jpg"
}
```

## payment

### pay

- POST
- https://bk.parikshapro.com/library/payment

- request

```json
{
  "paymentId": null,
  "paymentMode": "CASH",
  "transactionId": "pp_cash_a9d95489-c409-4494-a3e9-a2488451151e",
  "transactionAmount": 400,
  "studentId": 962,
  "validTo": "2025-06-29T18:30:00.000Z",
  "validFrom": "2025-05-31T18:30:00.000Z",
  "officeId": 92,
  "seatNumber": 4,
  "lockerNumber": 1,
  "paymentDate": "2025-07-09T18:30:00.000Z",
  "paymentType": "MONTHLY_FEE",
  "shiftId": "204"
}
```

- response

```json
{
  "paymentId": 2140,
  "transactionId": "pp_cash_a9d95489-c409-4494-a3e9-a2488451151e",
  "transactionAmount": 400,
  "paymentMode": "CASH",
  "paymentDate": "2025-07-09T18:30:00.000+0000",
  "studentId": 962,
  "officeId": 92,
  "shiftId": null,
  "seatNumber": null,
  "lockerNumber": null,
  "validTo": "2025-06-29T18:30:00.000+0000",
  "validFrom": "2025-05-31T18:30:00.000+0000",
  "updatedDate": "2025-07-10T14:37:11.683+0000",
  "createdDate": "2025-07-10T14:37:11.683+0000",
  "isActive": true,
  "year": 2025,
  "month": 7,
  "totalTransactionAmount": null,
  "paymentType": "MONTHLY_FEE",
  "studentName": null
}
```

### last paid

- GET https://bk.parikshapro.com/library/payment/last/962

- response

```json
{
  "paymentId": 2140,
  "transactionId": "pp_cash_a9d95489-c409-4494-a3e9-a2488451151e",
  "transactionAmount": 400,
  "paymentMode": "CASH",
  "paymentDate": "2025-07-09T18:30:00.000+0000",
  "studentId": 962,
  "officeId": 92,
  "shiftId": null,
  "seatNumber": null,
  "lockerNumber": null,
  "validTo": "2025-06-29T18:30:00.000+0000",
  "validFrom": "2025-05-31T18:30:00.000+0000",
  "updatedDate": "2025-07-10T14:37:11.683+0000",
  "createdDate": "2025-07-10T14:37:11.683+0000",
  "isActive": true,
  "year": 2025,
  "month": 7,
  "totalTransactionAmount": null,
  "paymentType": "MONTHLY_FEE",
  "studentName": null
}
```

## auth forgotpassword

- https://bk.parikshapro.com/users/forgotpwd/junkielabs.cr9

```
x-library-tenant : libcr9
```
- response
```json
true
```

## auth reset password

- POST https://bk.parikshapro.com/users/resetpwd?username=junkielabs.cr9&randomToken=981948&password=rrsinha22

x-library-tenant : libcr9
```json
true
```

## auth resend code

- POST https://bk.parikshapro.com/users/forgotpwd/resendcode/junkielabs.cr9
  x-library-tenant : libcr9

```json
true
```
