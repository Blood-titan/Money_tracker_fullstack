import requests


jjsson = { "tset" :[
  { "category": "Salary", "amount": 4532.40, "date": "2025-07-19" },
  { "category": "Freelance", "amount": 820.50, "date": "2025-07-03" },
  { "category": "Investments", "amount": 390.00, "date": "2025-06-28" },
  { "category": "Bonus", "amount": 1250.00, "date": "2025-07-05" },
  { "category": "Other", "amount": 210.25, "date": "2025-06-30" },
  { "category": "Salary", "amount": 4720.75, "date": "2025-07-01" },
  { "category": "Freelance", "amount": 740.00, "date": "2025-07-12" },
  { "category": "Investments", "amount": 315.00, "date": "2025-07-15" },
  { "category": "Bonus", "amount": 1800.00, "date": "2025-06-25" },
  { "category": "Other", "amount": 95.50, "date": "2025-06-27" },
  { "category": "Salary", "amount": 4600.60, "date": "2025-07-07" },
  { "category": "Freelance", "amount": 930.80, "date": "2025-06-22" },
  { "category": "Investments", "amount": 270.00, "date": "2025-07-06" },
  { "category": "Bonus", "amount": 1650.00, "date": "2025-07-13" },
  { "category": "Other", "amount": 120.10, "date": "2025-07-14" },
  { "category": "Salary", "amount": 4950.30, "date": "2025-07-08" },
  { "category": "Freelance", "amount": 860.00, "date": "2025-07-10" },
  { "category": "Investments", "amount": 305.50, "date": "2025-07-11" },
  { "category": "Bonus", "amount": 1400.00, "date": "2025-06-24" },
  { "category": "Other", "amount": 88.75, "date": "2025-06-29" },
  { "category": "Salary", "amount": 4755.90, "date": "2025-07-16" },
  { "category": "Freelance", "amount": 720.45, "date": "2025-06-20" },
  { "category": "Investments", "amount": 410.20, "date": "2025-07-09" },
  { "category": "Bonus", "amount": 1500.00, "date": "2025-06-26" },
  { "category": "Other", "amount": 205.35, "date": "2025-06-30" },
  { "category": "Salary", "amount": 4685.60, "date": "2025-07-03" },
  { "category": "Freelance", "amount": 800.00, "date": "2025-06-21" },
  { "category": "Investments", "amount": 290.00, "date": "2025-07-02" },
  { "category": "Bonus", "amount": 1300.00, "date": "2025-07-04" },
  { "category": "Other", "amount": 155.00, "date": "2025-06-23" },
  { "category": "Salary", "amount": 4880.40, "date": "2025-07-06" },
  { "category": "Freelance", "amount": 910.90, "date": "2025-07-17" },
  { "category": "Investments", "amount": 330.75, "date": "2025-07-01" },
  { "category": "Bonus", "amount": 1700.00, "date": "2025-07-12" },
  { "category": "Other", "amount": 180.00, "date": "2025-07-15" },
  { "category": "Salary", "amount": 4700.00, "date": "2025-07-05" },
  { "category": "Freelance", "amount": 850.00, "date": "2025-07-14" },
  { "category": "Investments", "amount": 310.20, "date": "2025-07-13" },
  { "category": "Bonus", "amount": 1600.00, "date": "2025-06-28" },
  { "category": "Other", "amount": 145.75, "date": "2025-07-10" },
  { "category": "Salary", "amount": 4625.80, "date": "2025-07-11" },
  { "category": "Freelance", "amount": 770.00, "date": "2025-06-27" },
  { "category": "Investments", "amount": 298.60, "date": "2025-07-17" },
  { "category": "Bonus", "amount": 1750.00, "date": "2025-06-22" },
  { "category": "Other", "amount": 110.50, "date": "2025-07-16" },
  { "category": "Salary", "amount": 4820.70, "date": "2025-07-19" },
  { "category": "Freelance", "amount": 890.00, "date": "2025-06-30" },
  { "category": "Investments", "amount": 365.00, "date": "2025-07-18" },
  { "category": "Bonus", "amount": 1550.00, "date": "2025-06-24" },
  { "category": "Other", "amount": 195.10, "date": "2025-07-09" },
  { "category": "Salary", "amount": 4780.25, "date": "2025-07-20" },
  { "category": "Freelance", "amount": 765.50, "date": "2025-07-07" },
  { "category": "Investments", "amount": 350.00, "date": "2025-06-25" },
  { "category": "Bonus", "amount": 1450.00, "date": "2025-07-08" },
  { "category": "Other", "amount": 170.90, "date": "2025-07-04" },
  { "category": "Salary", "amount": 4900.50, "date": "2025-07-02" },
  { "category": "Freelance", "amount": 920.00, "date": "2025-06-23" },
  { "category": "Investments", "amount": 320.80, "date": "2025-06-29" },
  { "category": "Bonus", "amount": 1350.00, "date": "2025-07-10" },
  { "category": "Other", "amount": 160.45, "date": "2025-07-06" },
  { "category": "Salary", "amount": 4705.90, "date": "2025-07-15" },
  { "category": "Freelance", "amount": 845.00, "date": "2025-06-20" },
  { "category": "Investments", "amount": 375.30, "date": "2025-06-28" },
  { "category": "Bonus", "amount": 1900.00, "date": "2025-07-01" },
  { "category": "Other", "amount": 135.00, "date": "2025-06-26" }
]


}

for jjsonn in jjsson["tset"]:
    response  = requests.post('http://localhost:8080/api/income/add', json=jjsonn ,timeout=60)
    print(jjsonn)
  
    print(response.status_code)
