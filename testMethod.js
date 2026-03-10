await fetch("http://localhost:6862/transactions/signAndBroadcast", {
    method:"POST",
    headers:{
        "Content-Type":"application/json"
    },
    body: JSON.stringify({
                             "contractId": "4jXhSp8c7iM5dykPsw1f7oJ7Nmi1o54LuFVesYaEuMSV",
                             "fee": 10,
                             "sender": "3NqyWD9RQeaMnKT6K3suLaYdh6n8AUE9ep4",
                             "password": "uuEDpWwSe6glar-9DXmfRQ",
                             "type": 104,
                             "params":
                             [
                                 {
                                    "type": "string",
                                    "key": "action",
                                    "value": "registration"
                                 },
                                 {
                                    "type": "string",
                                    "key": "name",
                                    "value": "maxTYRON"
                                 },
                                 {
                                    "type": "integer",
                                    "key": "age",
                                    "value": 22
                                 },
                                 {
                                    "type": "string",
                                    "key": "password",
                                    "value": "ggdhefttughtde"
                                 },
                             ],
                             "version": 2,
                             "contractVersion": 1
                         }
    )
})
