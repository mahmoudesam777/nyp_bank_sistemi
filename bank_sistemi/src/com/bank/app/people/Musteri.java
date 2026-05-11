package com.bank.app.people;

import java.util.ArrayList;
import java.util.Random;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;

// Müşteri sınıfı Kişi sınıfından miras alır
public class Musteri extends Kisi {
    // Müşterinin özellikleri (fields private olarak oluşturdum)
    private String musteriNumarasi;
    // hesaplar için bir ArrayList nesnesi kullanıyorum, ve alacağımız değerler BankaHesabi türünden olacak
    private ArrayList<BankaHesabi> hesaplar;
    // Aynı şekilde kredi kartları için ve alacağımız değerler KrediKarti türünden olacak
    private ArrayList<KrediKarti> krediKartlari;

    // Müşterinin constructor'ı, yeni bir Müşteri oluşturmak için, ad, soyad, email ve telefon numarası parametreleri kullanır
    public Musteri(String ad, String soyad, String email, int telefonNumarasi) {
        // Ata sınıfın constructor'ını çağır
        super(ad, soyad, email, telefonNumarasi);
        // Random nesnesi oluşturuyorum, sonra onu kullanarak bir müşteri numarası oluşturuyorum
        Random randomNesnesi = new Random();
        // Müşteri numarası için StringBuilder oluştur
        StringBuilder personelIDStrBuilder = new StringBuilder();
        // bu döngü içinde her iterasiyonda rastgele bir sayı üretip, string builder'a ekliyorum
        for (int i = 0; i < 8; i++) {
            personelIDStrBuilder.append(randomNesnesi.nextInt(10));
        }
        // Ardından bu string builder'daki sayıları birleştirip, müşteri numarasına atıyorum, toString metodu kullanarak
        this.musteriNumarasi = personelIDStrBuilder.toString();
        // Ardından hesaplar ve kredi kartları için boş ArrayList'ler oluşturuyorum
        this.hesaplar = new ArrayList<BankaHesabi>();
        this.krediKartlari = new ArrayList<KrediKarti>();
        System.out.println(ad + " adlı müşteri oluşturuldu. Müşteri No: " + this.musteriNumarasi);
    }


    public void hesapEkle(String hesapTuru) {
        // Önce bir hesap türü kontrol ediyorum, kullanıcı bize bir tür belirlememişse hata veriyorum
        if (hesapTuru == null) {
            System.out.println("Geçersiz hesap türü.");
            return;
        }
        // Hesap türünü küçük harfe çeviriyorum sonraki adımda karşılaştırmak için
        String tur = hesapTuru.toLowerCase();

        // Hesap türüne göre ilgili hesap türünü oluşturup, hesaplar listesine ekliyorum
        if (tur.equals("vadesizhesap")) {
            VadesizHesap vh = new VadesizHesap(0.0);
            hesaplar.add(vh);
            System.out.println(getAd() + " adlı müşteriye Vadesiz Hesap eklendi. IBAN: " + vh.getIban());
        } else if (tur.equals("yatirimhesabi")) {
            YatirimHesabi yh = new YatirimHesabi(0.0);
            hesaplar.add(yh);
            System.out.println(getAd() + " adlı müşteriye Yatırım Hesabı eklendi. IBAN: " + yh.getIban());
        } else {
            // ve eğer geçersiz bir hesap türü girilirse hata mesajı veriyorum
            System.out.println("Geçersiz hesap türü: " + hesapTuru);
        }
    }


    public void krediKartiEkle(double limit) {
        // Kredi kartı oluşturuyorum
        KrediKarti kart = new KrediKarti(limit, 0.0);
        // Kredi kartını kredi kartları listesine ekliyorum
        krediKartlari.add(kart);
        // Kredi kartı eklendiğini bildiriyorum
        System.out.println(getAd() + " adlı müşteriye kredi kartı eklendi. Kart No: " + kart.getKartNumarasi());
    }


    // hesabı silmek için method, ama Önce bakiye kontrolü yapıyorum
    public void hesapSil(BankaHesabi hesap) {
        // eğer bakiye 0 dan büyükse uyarı veriyorum, cünkü bakiyeli hesabı silemeyiz
        if (hesap.getBakiye() > 0) {
            System.out.println("Lütfen öncelikle bakiyenizi başka bir hesaba aktarınız.");
        } else if (hesap.getBakiye() == 0) {
            // bakiye 0 ise hesabı listeden cikariyorum
            hesaplar.remove(hesap);
            System.out.println("Hesap başarıyla silindi. IBAN: " + hesap.getIban());
        }
    }

    // kredi kartı silmek için method, ayni sekilde borç kontrolü yapıyorum
    public void krediKartiSil(KrediKarti kart) {
        // eğer borç 0 değilse kartı silemeyiz, Önce borç ödenmeli
        if (kart.getGuncelBorc() != 0) {
            System.out.println("lütfen öncelikle borç ödemesi yapınız");
        } else {
            // borç yoksa kartı listeden cikariyorum
            krediKartlari.remove(kart);
            System.out.println("Kredi kartı başarıyla silindi. Kart No: " + kart.getKartNumarasi());
        }
    }

    // müşteri numarası getter method, dışardan erişebilmek için
    public String getMusteriNumarasi() { 
        return musteriNumarasi; 
    }

    // müşteri numarası setter method, dışardan değiştirmek için
    public void setMusteriNumarasi(String musteriNumarasi) { 
        this.musteriNumarasi = musteriNumarasi; 
    }

    // hesaplar listesi getter method, dışardan erişebilmek için
    public ArrayList<BankaHesabi> getHesaplar() { 
        return hesaplar; 
    }

    // hesaplar listesi setter method, dışardan değiştirmek için
    public void setHesaplar(ArrayList<BankaHesabi> hesaplar) { 
        this.hesaplar = hesaplar; 
    }

    // kredi kartları listesi getter method, dışardan erişebilmek için
    public ArrayList<KrediKarti> getKrediKartlari() { 
        return krediKartlari; 
    }
    
    // kredi kartları listesi setter method, dışardan değiştirmek için
    public void setKrediKartlari(ArrayList<KrediKarti> krediKartlari) { 
        this.krediKartlari = krediKartlari;
    }

    
    // to string, müşterinin tüm bilgileri hesaplar ve kartlariyla beraber yazdırmak için
    // override yaptım Object sınıfından gelen toString methodunu, bu şekilde isim yanlış yazılırsa java hata verir
    @Override
    public String toString() {
        // bilgileri biriktirmek için bir StringBuilder olusturuyorum
        StringBuilder veriStringBuilder = new StringBuilder();
        // Önce müşteri numarası ve ata sınıftan gelen bilgileri ekliyorum
        veriStringBuilder.append("Müşteri No: ").append(musteriNumarasi)
          .append(", ").append(super.toString()).append("\n")
          .append("  Hesaplar (").append(hesaplar.size())
          .append("):\n");

        // bu döngüde hesaplar ArrayList'inden tüm hesaplar tek tek alıp bizim string builder'e ekliyorum 
        for (BankaHesabi hesap : hesaplar) {
            veriStringBuilder.append("    - ").append(hesap.toString()).append("\n");
        }

        // ardindan kredi kartlari ekliyorum
        veriStringBuilder.append("  Kredi Kartları (").append(krediKartlari.size()).append("):\n");
        for (KrediKarti kart : krediKartlari) {
            veriStringBuilder.append("    - ").append(kart.toString()).append("\n");
        }
        // son olarak string builder'i string'e cevirip geri döndürüyorum
        return veriStringBuilder.toString();
    }
}
