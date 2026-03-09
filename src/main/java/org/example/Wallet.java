package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Wallet {

    private final List<String> card;
    private final Map<Integer, Integer> money;
    private String name;
    private Owner owner;

    private final int[] pecahan = {
            100, 200, 500, 1000,
            2000, 5000, 10000,
            20000, 50000, 100000
    };

    public Wallet() {
        this.card = new ArrayList<>();
        this.money = new LinkedHashMap<>();

        for (int value : pecahan) {
            money.put(value, 0);
        }
    }

    public int TotalMoney() {
        int total = 0;
        for (int value : pecahan) {
            total += value * money.get(value);
        }
        return total;
    }

    public void deposit(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must be >= 0");
        }
        if (amount == 0) {
            return;
        }
        if (amount % pecahan[0] != 0) {
            throw new IllegalArgumentException("amount must be multiple of " + pecahan[0]);
        }

        int smallest = pecahan[0];
        money.put(smallest, money.get(smallest) + (amount / smallest));
    }

    public int withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be > 0");
        }
        if (amount % pecahan[0] != 0) {
            throw new IllegalArgumentException("amount must be multiple of " + pecahan[0]);
        }
        if (amount > TotalMoney()) {
            throw new InsufficientFundsException();
        }

        int[] used = new int[pecahan.length];
        boolean ok = findCombination(amount, pecahan.length - 1, used);
        if (!ok) {
            throw new InsufficientFundsException();
        }

        for (int i = 0; i < pecahan.length; i++) {
            int take = used[i];
            if (take > 0) {
                int denom = pecahan[i];
                money.put(denom, money.get(denom) - take);
            }
        }

        return TotalMoney();
    }

    public void addMoney(int amount) {
        if (amount <= 0) {
            return;
        }

        if (amount % pecahan[0] != 0) {
            return;
        }

        int remaining = amount;

        for (int i = pecahan.length - 1; i >= 0; i--) {
            int denom = pecahan[i];
            int count = remaining / denom;
            if (count > 0) {
                money.put(denom, money.get(denom) + count);
                remaining %= denom;
            }
        }
    }

    private boolean findCombination(int amount, int idx, int[] used) {
        if (amount == 0) {
            return true;
        }
        if (idx < 0) {
            return false;
        }

        int denom = pecahan[idx];
        int available = money.get(denom);
        int maxTake = Math.min(available, amount / denom);

        for (int take = maxTake; take >= 0; take--) {
            used[idx] = take;
            int nextAmount = amount - (take * denom);
            if (findCombination(nextAmount, idx - 1, used)) {
                return true;
            }
        }

        used[idx] = 0;
        return false;
    }

    public String takeMoney(int a) {
        int amount = a;
        if (amount <= 0) {
            return "Uang tak mencukupi";
        }
        if (amount % pecahan[0] != 0) {
            return "Uang tak mencukupi";
        }
        if (amount > TotalMoney()) {
            return "Uang tak mencukupi";
        }

        int[] used = new int[pecahan.length];
        boolean ok = findCombination(amount, pecahan.length - 1, used);
        if (!ok) {
            return "Uang tak mencukupi";
        }

        for (int i = 0; i < pecahan.length; i++) {
            int take = used[i];
            if (take > 0) {
                int denom = pecahan[i];
                money.put(denom, money.get(denom) - take);
            }
        }

        return "Uang berhasil diambil. Sisa saldo Anda Rp." + TotalMoney();
    }

    public void addCard(String a) {
        this.card.add(a);
    }

    public String takeCard(int a) {
        if (this.card.remove(String.valueOf(a))) {
            return "Kartu Berhasil Diambil";
        }
        return "Kartu tak ditemukan";
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public Map<Integer, Integer> getMoney() {
        return Collections.unmodifiableMap(money);
    }

    public List<String> getCard() {
        return card;
    }

    public String getName() {
        return name;
    }

    public Owner getOwner() {
        return owner;
    }
}
