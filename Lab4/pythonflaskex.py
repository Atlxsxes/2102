#already given code has been modified but the original is from the wonder-phil week 5
# Define the Flask app
import math
from flask import Flask, request, jsonify
app = Flask(__name__)


def comp_factors(n: int) -> list[int]:
  """Compute factor"""
  if n <= 1:
    return [n] 
  is_prime = True
  for i in range(2, int(math.isqrt(n)) + 1):
    if n%i == 0:
      is_prime = False
      break
  if is_prime:
    return [n]
  factors = [1]
  divisor = 2
  temp = n
  while temp > 1:
        while temp % divisor == 0:
            factors.append(divisor)
            temp //= divisor
        divisor += 1
        if divisor * divisor > temp:
            if temp > 1:
                factors.append(temp)
            break
  return factors



def home():
  return "Hello from Flask!"

@app.route('/', methods=['GET'])
def root():
  print(f"Hello at the root")
  return jsonify({'main endpoint':'Ack'})

@app.route('/greeting', methods=['GET'])
def greeting():
  data = request.json
  name = data.get('name')
  return jsonify({'message': f'Hello {name}'})

# Windows> curl.exe -X POST -H "Content-Type: application/json" -d "{\"name\":\"Alice\",\"address\":\"Wonderland\"}" http://localhost:5000/submit
@app.route('/submit', methods=['POST'])
def submit():
  data = request.json
  name = data.get('name')
  address = data.get('address')
  print(f"You entered: Name={name}, Address={address}")
  return jsonify({'message': f'You sent name: {name} and address: {address}'})

#back end point for factor
@app.route("/factors", methods=["POST"])
def factors_endpoint():
    data = request.json or {}
    in_int = data.get("inINT")
    if in_int is None or not isinstance(in_int, int):
       return (jsonify({"error": "Missing or invalid 'inINT'. Must be an integer."}),400,)

    if in_int < 1:
        return (
            jsonify({"error": "'inINT' must be a positive integer greater than 0."}),
            400,
        )

    result_list = comp_factors(in_int)
    return jsonify(result_list)
if __name__ == '__main__':
  app.run(host='0.0.0.0', port=5000, debug=True)