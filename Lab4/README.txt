how to run;
terminal 1 :
python3 pythonflaskex.python

terminal 2 :
Invoke-RestMethod -Method Post -Uri "http://127.0.0.1:5000/factors" -ContentType "application/json" -Body '{"inINT":12}'
output will be 
1
2
2
3