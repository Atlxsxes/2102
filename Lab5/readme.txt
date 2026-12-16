python3 app.py
^Run in terminal 1

|
V Terminal 2 

add subscribers
curl -X POST -H "Content-Type: application/json" -d "{\"name\":\"Grace\",\"URI\":\"http://example.com\"}" http://localhost:5000/add-subscriber
curl -X POST -H "Content-Type: application/json" -d "{\"name\":\"Ada\",\"URI\":\"http://example.com\"}" http://localhost:5000/add-subscriber
curl -X POST -H "Content-Type: application/json" -d "{\"name\":\"Alan\",\"URI\":\"http://example.com\"}" http://localhost:5000/add-subscriber

view subscribers
curl http://localhost:5000/list-subscribers

delete subscribers
curl -X DELETE -H "Content-Type: application/json" -d "{\"name\":\"Grace\"}" http://localhost:5000/delete-subscriber
curl -X DELETE -H "Content-Type: application/json" -d "{\"name\":\"Ada\"}" http://localhost:5000/delete-subscriber
curl -X DELETE -H "Content-Type: application/json" -d "{\"name\":\"Alan\"}" http://localhost:5000/delete-subscriber