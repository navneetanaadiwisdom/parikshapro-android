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

### Signup resend

- GET https://bk.parikshapro.com/users/resend/code/libt1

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

-
POST https://bk.parikshapro.com/users/resetpwd?username=junkielabs.cr9&randomToken=981948&password=rrsinha22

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

## google

- https://bk.parikshapro.com/users/google/login
  Request Method
  POST
- x-library-tenant: lib123

```json
{
  "idToken": "eyJhbGciOiJSUzI1NiIsImtpZCI6IjE0OTljMTU0Y2NjOGEyNWUyNGQ4ZGU4YjFhOWY4NDVhZWZiNmYzY2EiLCJ0eXAiOiJKV1QifQ.eyJpc3MiOiJodHRwczovL2FjY291bnRzLmdvb2dsZS5jb20iLCJhenAiOiI1Mzk4Mjc2MzY0NDAtNWt1YXB2dnYyNDBucjVvaTFrOHM2ZDUxbXFoaG5zZTguYXBwcy5nb29nbGV1c2VyY29udGVudC5jb20iLCJhdWQiOiI1Mzk4Mjc2MzY0NDAtNWt1YXB2dnYyNDBucjVvaTFrOHM2ZDUxbXFoaG5zZTguYXBwcy5nb29nbGV1c2VyY29udGVudC5jb20iLCJzdWIiOiIxMDU4MzcwMTc0MDg4Mjg3MzIwODQiLCJlbWFpbCI6Imp1bmtpZWxhYnMudGVzdEBnbWFpbC5jb20iLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwibmJmIjoxNzU2MTE2NDE5LCJuYW1lIjoiSnVua2llbGFicyBUZXN0IiwicGljdHVyZSI6Imh0dHBzOi8vbGgzLmdvb2dsZXVzZXJjb250ZW50LmNvbS9hL0FDZzhvY0ptUi1sQkJ6NGZRcnZOREl0Ty1WZndGU3Y2N3NVVkQ0dmZfSWJIZlpjT0hhM3l2dz1zOTYtYyIsImdpdmVuX25hbWUiOiJKdW5raWVsYWJzIiwiZmFtaWx5X25hbWUiOiJUZXN0IiwiaWF0IjoxNzU2MTE2NzE5LCJleHAiOjE3NTYxMjAzMTksImp0aSI6IjYyZTA2MjM0N2M2OTdlOTViM2RhYzY1MzYyOTI0ODJiZTFhMjgyZWIifQ.CoPd-grbz7g11u3f_f5De5HIt8pjA-4zTAZOkUMOA2O4QzPWZ9o_vbugFQUvw2JAkP91jnioYBoSywlTDGvF-Dl2WmotF6RPKCK5Mi0eal8LNRR5R2asvpom76Tc2FFc1r0CjAIrBWPuNYwV4rWZbCKiVY8dN353ZdeeK2KrVvwzB-e_ascflw8it9c6wE_rCvlWWOeZKDJzl4z2aYrNC_AS0cTJS2jrbOGUz6UxLEGYU_4vEYSR015g6fwSiB-zYSQZlOgg_j-0iGPz1nphW8-qPKXsiJ9mxF2W09FAnMIWZDr47sRyvHKc-nhuQrZi2TQuJeK8DVbEbc_CefxffQ"
}
```

```json
{
  "name": "Junkielabs Test",
  "message": "User junkielabs.test@gmail.com logged in",
  "email": "junkielabs.test@gmail.com"
}
```

## student 

###

-- https://bk.parikshapro.com/students/rejoin/2653
- payload
```json

{"id":2653,"firstName":"Lag2","middleName":null,"lastName":"","emailId":"gaj@hja.jsj","contact":"8654312345","gender":"MALE","whatsAppContact":"8654312345","photoPath":null,"signaturePath":null,"govtIdPath":null,"address":null,"city":null,"state":null,"country":null,"zipcode":null,"registrationDate":"2025-10-07T18:30:00.000+0000","exam":null,"guardianName":null,"relation":null,"educationalQualification":null,"bloodGroup":null,"guardianEmergencyContact":null,"status":"DELETED","officeId":null,"seatAllocation":{"seatAllocationId":2107,"studentId":2653,"officeId":180,"shiftId":"403","seatNumber":4,"validTo":null,"validFrom":null,"isActive":false,"autoDeallocation":null},"lockerAllocation":{"lockerAllocationId":199,"studentId":2653,"officeId":180,"lockerNumber":1,"validTo":null,"validFrom":null,"isActive":false},"officeName":"Tyt1","shiftName":"Xtbtyhfu","seatNumber":4}
```
- response
```boolean```

## subscription

###  

-- https://bk.parikshapro.com/library/client/subscription/bytenant/lib123

```json
{
  "clientSubscriptionId": 14,
  "tenantId": "lib123",
  "clientId": 905,
  "subscriptionId": 1,
  "startDate": "2025-06-04T00:00:00.000+0000",
  "endDate": "2025-09-02T00:00:00.000+0000",
  "subscriptionDto": null
}

```

-- https://bk.parikshapro.com/library/subscription/list

```json
[
  {
    "subscriptionId": 1,
    "planType": "FREE",
    "description": "FREE PLAN",
    "price": 0.00,
    "durationInDays": 90
  },
  {
    "subscriptionId": 2,
    "planType": "MONTHLY",
    "description": "1 MONTH PLAN",
    "price": 1.00,
    "durationInDays": 30
  },
  {
    "subscriptionId": 3,
    "planType": "YEARLY",
    "description": "1 YEAR PLAN",
    "price": 10.00,
    "durationInDays": 365
  }
]
```

-- https://bk.parikshapro.com/library/office/client/lib123

```json

[
  {
    "id": 92,
    "name": "dsds",
    "address": "Patna city",
    "city": "patna",
    "state": "Bihar",
    "zipcode": "800008",
    "country": "India",
    "officeManager": "off1M",
    "totalSeat": 20,
    "shiftIds": null,
    "isActive": true,
    "shifts": null,
    "totalLocker": 80,
    "lockerFee": null,
    "registrationFee": null
  },
  {
    "id": 180,
    "name": "Tyt1",
    "address": "qwee",
    "city": "Sghgh",
    "state": "Bihar",
    "zipcode": "800852",
    "country": "India",
    "officeManager": "weds",
    "totalSeat": 20,
    "shiftIds": null,
    "isActive": true,
    "shifts": null,
    "totalLocker": null,
    "lockerFee": null,
    "registrationFee": null
  }
]

```
## share bill

```

*Js Hdhh* (_Payment Receipt_)

Office: dsds
Locker No: 5
Valid From: Aug 1, 2025
Valid To: Aug 31, 2025
Payment Mode: CASH
Payment Id: pp_cash_20bc7001-2b1d-4e92-a502-f5a2a4094c0b
Payment Date: Aug 29, 2025
Paid Amount: ₹90.00

This is computer generated invoice hence signature is not required.


```


## subscriptions

- order -> phonepay -> check_status -> payment

### check-status

 -- GET https://node-bk.parikshapro.com/check-status?merchantOrderId=510084c6-7565-4011-92db-1bb3e54de14b

- `merchantOrderId=510084c6-7565-4011-92db-1bb3e54de14b`

```json
{
    "orderId": "OMO2512100208347360725075V",
    "state": "COMPLETED",
    "currency": "INR",
    "amount": 100,
    "payableCurrency": "INR",
    "payableAmount": 100,
    "feeCurrency": "INR",
    "feeAmount": 0,
    "expireAt": 1765313614737,
    "paymentDetails": [
        {
            "transactionId": "OM2512100208372647713887V",
            "paymentMode": "UPI_QR",
            "timestamp": 1765312717348,
            "currency": "INR",
            "amount": 100,
            "payableCurrency": "INR",
            "payableAmount": 100,
            "feeCurrency": "INR",
            "feeAmount": 0,
            "state": "COMPLETED",
            "instrument": {
                "type": "ACCOUNT",
                "maskedAccountNumber": "XXXXXX8195",
                "ifsc": "SBIN0010368",
                "accountType": "SAVINGS",
                "bankId": "SBIN"
            },
            "rail": {
                "type": "UPI",
                "utr": "569939737793",
                "upiTransactionId": "YBL96d6dc7e0f1049fa8a11886077edaa19",
                "vpa": "83XXXXXX63@ybl"
            },
            "splitInstruments": [
                {
                    "instrument": {
                        "type": "ACCOUNT",
                        "maskedAccountNumber": "XXXXXX8195",
                        "ifsc": "SBIN0010368",
                        "accountType": "SAVINGS",
                        "bankId": "SBIN"
                    },
                    "rail": {
                        "type": "UPI",
                        "utr": "569939737793",
                        "upiTransactionId": "YBL96d6dc7e0f1049fa8a11886077edaa19",
                        "vpa": "83XXXXXX63@ybl"
                    },
                    "currency": "INR",
                    "amount": 100
                }
            ]
        }
    ]
}


```


#### if pending
```json
{
    "orderId": "OMO2512100541148250725552V",
    "state": "PENDING",
    "currency": "INR",
    "amount": 200,
    "expireAt": 1765326374825,
    "paymentDetails": [
        {
            "transactionId": "OM2512100541162002414481V",
            "paymentMode": "UPI_QR",
            "timestamp": 1765325476320,
            "currency": "INR",
            "amount": 200,
            "payableCurrency": "INR",
            "payableAmount": 200,
            "feeCurrency": "INR",
            "feeAmount": 0,
            "state": "FAILED",
            "errorCode": "TXN_NOT_COMPLETED",
            "detailedErrorCode": "TXN_AUTO_FAILED"
        }
    ]
}
```

#### if failed

```json
{
    "orderId": "OMO2512100704474211344686V",
    "state": "FAILED",
    "currency": "INR",
    "amount": 200,
    "expireAt": 1765331387421,
    "errorCode": "TXN_CANCELLED",
    "detailedErrorCode": "REQUEST_CANCEL_BY_REQUESTEE",
    "paymentDetails": [
        {
            "transactionId": "OM2512100704483492051449V",
            "paymentMode": "UPI_QR",
            "timestamp": 1765330488496,
            "currency": "INR",
            "amount": 200,
            "payableCurrency": "INR",
            "payableAmount": 200,
            "feeCurrency": "INR",
            "feeAmount": 0,
            "state": "FAILED",
            "errorCode": "TXN_CANCELLED",
            "detailedErrorCode": "REQUEST_CANCEL_BY_REQUESTEE"
        }
    ]
}
```

### payment

- POST https://bk.parikshapro.com/library/client/payment
  
- request
```json

  {
    "amount":1,
    "libraryPaymentStatus":"COMPLETED",
    "transactionId":"OM2512100208372647713887V", 
    "orderId":"OMO2512100208347360725075V", 
    "libraryPaymentMethod":"UPI_QR", 
    "clientSubscriptionId":2,"tenantId":"pay1"
  }

```

- response
```json
{
    "clientPaymentId": 100,
    "razorpayOrderId": null,
    "razorpayPaymentId": null,
    "razorpaySignature": null,
    "clientId": 1135,
    "clientSubscriptionId": 2,
    "amount": 1,
    "paymentDate": "2025-12-09T20:39:38.610+0000",
    "libraryPaymentStatus": "COMPLETED",
    "libraryPaymentMethod": "UPI_QR",
    "receipt": null,
    "tenantId": "pay1",
    "orderId": "OMO2512100208347360725075V",
    "transactionId": "OM2512100208372647713887V"
}
```

#### if pending

- request
```json
{
"amount":2,
"libraryPaymentStatus":"PENDING",
"transactionId":"OM2512100541162002414481V",
"orderId":"OMO2512100541148250725552V",
"libraryPaymentMethod":"UPI_QR",
"clientSubscriptionId":2,
"tenantId":"pay1"
}
```

- response
 ```json
{
    "clientPaymentId": 102,
    "razorpayOrderId": null,
    "razorpayPaymentId": null,
    "razorpaySignature": null,
    "clientId": 1135,
    "clientSubscriptionId": 2,
    "amount": 2,
    "paymentDate": "2025-12-10T00:25:20.358+0000",
    "libraryPaymentStatus": "PENDING",
    "libraryPaymentMethod": "UPI_QR",
    "receipt": null,
    "tenantId": "pay1",
    "orderId": "OMO2512100541148250725552V",
    "transactionId": "OM2512100541162002414481V"
}
```

#### if failed

- request
```json
{
  "amount":2,
  "libraryPaymentStatus":"FAILED",
  "transactionId":"OM2512100704483492051449V",
  "orderId":"OMO2512100704474211344686V",
  "libraryPaymentMethod":"UPI_QR",
  "clientSubscriptionId":2,
  "tenantId":"pay1"
}

```

- response
```json
{
    "clientPaymentId": 105,
    "razorpayOrderId": null,
    "razorpayPaymentId": null,
    "razorpaySignature": null,
    "clientId": 1135,
    "clientSubscriptionId": 2,
    "amount": 2,
    "paymentDate": "2025-12-10T01:35:01.629+0000",
    "libraryPaymentStatus": "FAILED",
    "libraryPaymentMethod": "UPI_QR",
    "receipt": null,
    "tenantId": "pay1",
    "orderId": "OMO2512100704474211344686V",
    "transactionId": "OM2512100704483492051449V"
}
```


