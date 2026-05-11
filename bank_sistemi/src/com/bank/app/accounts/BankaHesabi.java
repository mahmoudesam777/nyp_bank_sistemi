package com.bank.app.accounts;

import java.util.Random;


// BankaHesabı sınıfı, vadesiz ve yatırım hesabları için ata sınıf olarak kullanıyoruz
public class BankaHesabi {
    // hesabın özellikleri (fields private olarak oluşturdum)
    private String iban;
    private double bakiye;

    // BankaHesabı'nın constructor'ı, yeni bir hesap oluşturmak için, bakiye parametresi alır, IBAN içeride otomatik üretilir
    public BankaHesabi(double bakiye) {
        // bakiye parametreden atıyorum
        this.bakiye = bakiye;

        // Random nesnesi oluşturuyorum, sonra ona kullanarak rastgele bir IBAN oluşturuyorum
        Random randomNesnesi = new Random();
        // IBAN için StringBuilder oluştur, başına TR ekliyorum
        StringBuilder ibanStringBuilder = new StringBuilder("TR");
        // bu döngü içinde her iterasiyonda rastgele bir sayı üretip, string builder'a ekliyorum
        for (int i = 0; i < 24; i++) {
            ibanStringBuilder.append(randomNesnesi.nextInt(10));
        }
        // Ardından bu string builder'daki sayıları birleştirip, IBAN'a atıyorum, toString metodu kullanarak
        this.iban = ibanStringBuilder.toString();
    }

    // IBAN getter method, dışardan erişebilmek için
    public String getIban() { 
        return iban;
    }

    // IBAN setter method, dışardan değiştirmek için
    public void setIban(String iban) { 
        this.iban = iban; 
    }

    // bakiye getter method, dışardan erişebilmek için
    public double getBakiye() { 
        return bakiye; 
    }

    // bakiye setter method, dışardan değiştirmek için
    public void setBakiye(double bakiye) { 
        this.bakiye = bakiye; 
    }


    // to string, hesabın IBAN ve bakiye bilgileri yazdırmak için, ayrıca toString metdou Object sınıfında olduğu için
    // override yaptım bu şekilde eğer metodun ismi yanlış yazsak java bize bir hata verir
    @Override
    public String toString() {
        return "IBAN: " + iban + ", Bakiye: " + bakiye + " TL";
    }
}
