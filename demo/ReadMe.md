


run tests
.\mvnw.cmd test
(should say 7 tests run)

password check

.\mvnw.cmd spring-boot:runcurl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/password-quality?password=StrongPass123!"

email valid check 

curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/email-address-valid?email=alan@ias.edu"


endpoint - consumes - returns
password quality - application/json password   -  "Password quality: <Weak | Moderate | Strong> (Score: X/5)"
email address valid - application/json email - Email check is valid or invalid  