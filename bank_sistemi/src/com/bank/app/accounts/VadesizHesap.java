package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;


// VadesizHesap sınıfı BankaHesabı sınıfından miras alır, para transferi ve kredi kartı borç ödeme yapabilir
public class VadesizHesap extends BankaHesabi {
    // hesap türünü tutacak field, sabit olarak "Vadesiz Hesap" olarak ataniyor
    private String hesapTuru;


    // VadesizHesap'ın constructor'ı, yeni bir vadesiz hesap oluşturmak için, bakiye parametresi alır
    public VadesizHesap(double bakiye) {
        // Ata sınıfın constructor'ını çağır, IBAN orda oluşturulacak
        super(bakiye);
        // hesap türünü sabit olarak atıyorum
        this.hesapTuru = "Vadesiz Hesap";
    }

    // para transferi method, bir hesaptan başka bir hesaba para gönderiyoruz
    public void paraTransferi(BankaHesabi aliciHesap, BankaHesabi gonderenHesap, double miktar) {
        // Önce gönderen hesapta yeterli bakiye var mı kontrol ediyorum, yoksa hata veriyorum
        if (gonderenHesap.getBakiye() < miktar) {
            System.out.println("Yetersiz bakiye, transfer gerçekleştirilemedi.");
            return;
        }

        // gönderen hesabın bakiyesinden miktarı düşüyorum
        gonderenHesap.setBakiye(gonderenHesap.getBakiye() - miktar);

        // ardından alıcı hesabın bakiyesine miktarı ekliyorum
        aliciHesap.setBakiye(aliciHesap.getBakiye() + miktar);

        // ve transferin gerçekleştiğini bildiriyorum
        System.out.println(miktar + " TL " + gonderenHesap.getIban() +
                " IBAN'ından " + aliciHesap.getIban() + " IBAN'ına transfer edildi.");
    }

   
    // kredi kartı borç ödeme method, bu hesaptan kartın borcunu ödemek için
    public void krediKartiBorcOdeme(KrediKarti kart, double miktar) {
        // Önce hesapta yeterli bakiye var mı kontrol ediyorum, yoksa hata veriyorum
        if (this.getBakiye() < miktar) {
            System.out.println("Yetersiz bakiye, kredi kartı borcu ödenemedi.");
            return;
        }

        // hesabın bakiyesinden ödeme miktarını düşüyorum
        this.setBakiye(this.getBakiye() - miktar);

        // kartın güncel borcundan da miktarı düşüyorum
        kart.setGuncelBorc(kart.getGuncelBorc() - miktar);

        // ardından kullanılabilir limiti yeniden hesaplayıp güncelliyorum, çünkü borç değişti
        kart.setKullanilabilirLimit(kart.getLimit() - kart.getGuncelBorc());

        // ödemenin gerçekleştiğini bildiriyorum
        System.out.println(miktar + " TL kredi kartı borcu ödendi. Kalan borç: " + kart.getGuncelBorc() + " TL");
    }

    // hesap türü getter method, dışardan erişebilmek için
    public String getHesapTuru() { 
        return hesapTuru; 
    }

    // hesap türü setter method, dışardan değiştirmek için
    public void setHesapTuru(String hesapTuru) { 
        this.hesapTuru = hesapTuru; 
    }

   
    // to string, vadesiz hesabın bilgileri yazdırmak için, ata sınıfın toString'i ile birleştiriyorum
    // override yaptım bu şekilde eğer metodun ismi yanlış yazsak java bize bir hata verir
    @Override
    public String toString() {
        return hesapTuru + " - " + super.toString();
    }
}
