package com.bank.app.people;

import java.util.ArrayList;
import java.util.Random;

// BankaPersoneli sınıfı Kişi sınıfından miras alır, kendisine bağlı bir müşteri listesi tutuyor
public class BankaPersoneli extends Kisi {
    // BankaPersoneli'nin özellikleri (fields private olarak oluşturdum)
    private String personelID;
    // müşteriler için bir ArrayList nesnesi kullanıyoruz, ve alacağımız değerler Musteri türünden olacak
    private ArrayList<Musteri> musteriler;

    // BankaPersoneli'nin constructor'ı, yeni bir personel oluşturmak için, ad, soyad, email ve telefon numarası parametreleri kullanır
    public BankaPersoneli(String ad, String soyad, String email, int telefonNumarasi) {
        // Ata sınıfın constructor'ını çağır
        super(ad, soyad, email, telefonNumarasi);

        // Random nesnesi oluşturuyorum, sonra onu kullanarak bir personelID oluşturuyorum
        Random randomNesnesi = new Random();
        // personel ID için StringBuilder oluştur
        StringBuilder personelIDStrBuilder = new StringBuilder();
        // bu döngü içinde her iterasiyonda rastgele bir sayı üretip, string builder'a ekliyorum
        for (int i = 0; i < 10; i++) {
            personelIDStrBuilder.append(randomNesnesi.nextInt(10));
        }
        // Ardından bu string builder'daki sayıları birleştirip, personel ID'ye atıyorum, toString method kullanarak
        this.personelID = personelIDStrBuilder.toString();

        // Ardından müşteriler için boş ArrayList oluşturuyorum
        this.musteriler = new ArrayList<Musteri>();
        
        System.out.println(ad + " adlı personel oluşturuldu. Personel ID: " + this.personelID);
    }

    // personel ID getter method, dışardan erişbilmek için
    public String getPersonelID() { 
        return personelID; 
    }

    // personel ID setter method, dışardan değiştirmek için
    public void setPersonelID(String personelID) { 
        this.personelID = personelID; 
    }

    // müşteriler listesi getter method, dışardan erişbilmek için
    public ArrayList<Musteri> getMusteriler() { 
        return musteriler; 
    }

    // müşteriler listesi setter method, dışardan değiştirmek için
    public void setMusteriler(ArrayList<Musteri> musteriler) { 
        this.musteriler = musteriler; 
    }

    // to string, personelin bilgileri ve müşteri sayısı yazdırmak için, ata sınıfın toString'i ile birleştiriyorum
    // override yaptım bu şekilde eğer metodun ismi yanlış yazsak java bize bir hata verir
    @Override
    public String toString() {
        return "Personel ID: " + personelID +
               ", " + super.toString() +
               ", Müşteri Sayısı: " + musteriler.size();
    }
}
