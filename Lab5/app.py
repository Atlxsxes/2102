from flask import Flask, request, jsonify
app = Flask(__name__)
subscribers = {}

def home():
  return "Hello from Flask!"

@app.route('/add-subscriber', methods=['POST'])
def add_subscriber():
  data = request.get_json()
  name = data.get('name')
  uri = data.get('URI')
  if not name or not uri:
        return jsonify({"error": "Missing name or URI"}), 400
  
  subscribers[name] = uri
  print(f"[Backend] Added subscriber: {name} -> {uri}")
  return jsonify({"message": f"Subscriber {name} added successfully"}), 200

@app.route('/greeting', methods=['GET'])
def greeting():
  data = request.json
  name = data.get('name')
  return jsonify({'message': f'Hello {name}'})


# Windows> curl.exe -X POST -H "Content-Type: application/json" -d "{\"name\":\"Alice\",\"address\":\"Wonderland\"}" http://localhost:5000/submit
@app.route('/list-subscribers', methods=['GET'])
def list_subscribers():
  return jsonify(list(subscribers.keys())), 200

@app.route('/delete-subscriber', methods=['DELETE'])
def delete_subscriber():
   data = request.get_json()
   name = data.get('name')
   if name in subscribers:
    del subscribers[name]
    print(f"[Backend] Deleted subscriber: {name}")
    return jsonify({"message": f"Subscriber {name} deleted"}), 200
   
   return jsonify({"error": "Subscriber not found"}), 404
if __name__ == '__main__':
  app.run(debug = True, port=5000)
  
