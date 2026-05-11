package com.bank.app.service;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
import com.bank.app.people.Musteri;
import com.bank.app.people.BankaPersoneli;



// BankaService sınıfı, Main'in çağıracağı tüm iş mantığı yapan sınıfı
// Main bir şey yapmıyor sadece bu sınıfın metodlarını çağırıyor
public class BankaService {

    // müşteri oluşturma method, yeni bir Müşteri nesnesi oluşturup geri döndürüyorum
    public Musteri musteriOlustur(String ad, String soyad, String email, int telefonNumarasi) {
        // yeni Müşteri nesnesi olusturup geri döndür
    	
        return new Musteri(ad, soyad, email, telefonNumarasi);
    }
    
    // banka personeli oluşturma method, yeni bir BankaPersoneli nesnesi oluşturup geri döndürüyorum
    public BankaPersoneli bankaPersoneliOlustur(String ad, String soyad, String email, int telefonNumarasi) {
        // yeni BankaPersoneli nesnesi olusturup geri döndür
        return new BankaPersoneli(ad, soyad, email, telefonNumarasi);
    }

        // banka personaline müşteri ekleme method, müşteriyi personelin listesine ekliyorum
    public void personeleMusteriEkle(BankaPersoneli personel, Musteri musteri) {
        // personelin müşteri listesine müşteriyi ekliyorum
        personel.getMusteriler().add(musteri);
        // müşterinin eklendiğini bildiriyorum
        System.out.println(musteri.getAd() + " adlı müşteri " + personel.getAd() + " adlı personele eklendi.");
    }

    // banka personalinin müşterilerini yazdırma method, personelin müşteri listesini konsola yazdırıyorum
    public void personelMusterileriniYazdir(BankaPersoneli personel) {
        // personelin müşteri listesini döngüyle geziyorum ve her müşteriyi yazdırıyorum
        System.out.println(personel.getAd() + " adlı personelin müşterileri:");
        for (Musteri m : personel.getMusteriler()) {
            System.out.println("  - " + m.toString());
        }
    }

    // müşteri adına vadesiz hesap açma method
    public VadesizHesap vadesizHesapAc(Musteri musteri) {
        // müşterinin hesap listesine bir vadesiz hesap ekliyorum, hesapEkle method kullanarak
        musteri.hesapEkle("vadesizhesap");
        // listenin son elemanı az önce eklenen hesap, onu cast edip (hesaplar BankaHesabi olduğu için) geri döndürüyorum
        return (VadesizHesap) musteri.getHesaplar().get(musteri.getHesaplar().size() - 1);
    }

   
    // müşteri adına yatırım hesabı açma method
    public YatirimHesabi yatirimHesabiAc(Musteri musteri) {
        // müşterinin hesap listesine bir yatırım hesabı ekliyorum, hesapEkle method kullanarak
        musteri.hesapEkle("yatirimhesabi");
        // aynı şekilde listenin son elemanı az önce eklenen hesap, onu cast edip (hesaplar BankaHesabi olduğu için) geri döndürüyorum
        return (YatirimHesabi) musteri.getHesaplar().get(musteri.getHesaplar().size() - 1);
    }

   
    // hesaba para yatırma method, yatırım hesabın paraEkle methodunu çağırıyorum
    public void paraYatir(YatirimHesabi hesap, double miktar) {
        hesap.paraEkle(miktar);
    }

   
    // hesaplar arasında para transferi method, transfer mantığı VadesizHesap üzerinde tanımlı
    // bu yüzden geçici bir vadesiz hesap nesnesi olusturup onun üzerinden çağırıyorum
    public void paraTransferi(BankaHesabi aliciHesap, BankaHesabi gonderenHesap, double miktar) {
        new VadesizHesap(0.0).paraTransferi(aliciHesap, gonderenHesap, miktar);
    }

   
    // müşteriye kredi kartı oluşturma method, ayrıca başlangıç borcu da ayarlıyorum
    public KrediKarti krediKartiOlusturma(Musteri musteri, double limit, double baslangicBorc) {
        // müşterinin kart listesine yeni kart ekliyorum
        musteri.krediKartiEkle(limit);
        // listenin son elemanı az önce eklenen kart
        KrediKarti kart = musteri.getKrediKartlari().get(musteri.getKrediKartlari().size() - 1);
        // ardından başlangıç borcunu ayarlıyorum
        kart.setGuncelBorc(baslangicBorc);
        // kullanılabilir limiti güncelliyorum, çünkü borç değişti
        kart.setKullanilabilirLimit(kart.getLimit() - kart.getGuncelBorc());
        // ve oluşturulan kartı geri döndür
        return kart;
    }

    // kredi kartı borcu ödeme method, vadesiz hesabın krediKartiBorcOdeme methodunu çağırıyorum
    public void krediKartiBorcOde(VadesizHesap vadesiz, KrediKarti kart, double miktar) {
        vadesiz.krediKartiBorcOdeme(kart, miktar);
    }

    // hesap silme method, gerekli şart kontrolünü Musteri.hesapSil kendi içinde yapıyor
    public void hesapSil(Musteri musteri, BankaHesabi hesap) {
        musteri.hesapSil(hesap);
    }
}
