def max_profit(prices, low, high):
    # Cazul de bază: intervalul are o singură zi, nu putem face tranzacție
    if high <= low:
        return 0
    
    # 1. Împărțim intervalul în două subintervale
    mid = (low + high) // 2
    
    # 2. Calculăm profitul maxim în subintervalul stâng și dreapta
    left_profit = max_profit(prices, low, mid)
    right_profit = max_profit(prices, mid + 1, high)
    
    # 3. Calculăm profitul maxim care poate fi realizat prin combinarea celor două subintervale
    min_price_left = min(prices[low:mid+1])  # Căutăm prețul minim în stânga
    max_price_right = max(prices[mid+1:high+1])  # Căutăm prețul maxim în dreapta
    
    # Profitul maxim obținut din tranzacția între stânga și dreapta
    cross_profit = max_price_right - min_price_left
    
    # 4. Returnăm maximul dintre profitul stâng, profitul drept și profitul combinat
    return max(left_profit, right_profit, cross_profit)

# Funcția principală pentru a apela algoritmul
def solve(prices):
    return max_profit(prices, 0, len(prices) - 1)

# Exemplu de test
prices = [5, 1, 6, 7, 2, 4, 20]
print(solve(prices))  # Ar trebui să returneze 6 (cumpărare în ziua 2, vânzare în ziua 7)
