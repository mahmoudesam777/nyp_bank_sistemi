package com.bank.app.main;

import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
import com.bank.app.people.Musteri;
import com.bank.app.people.BankaPersoneli;
import com.bank.app.service.BankaService;

// Main sınıfı, programın başladığı yer, herhangi bir iş mantığı içermiyor sadece BankaService'i çağırıyor
public class Main {

    // main method, programın giriş noktası
    public static void main(String[] args) {
        // BankaService nesnesi oluşturuyorum, tüm işlemleri bunun üzerinden yapacağım
        BankaService servis = new BankaService();

        // müşteri oluşturma, servis methodunu çağırıp dönen müşteriyi değişkene atıyorum
        Musteri musteri = servis.musteriOlustur("Ali", "Demir", "ali.demir@mail.com", 05440000000);
        BankaPersoneli personel = servis.bankaPersoneliOlustur("Mehmet", "Yilmaz", "mehmet@gmail.com", 05440000000);
        
        servis.personeleMusteriEkle(personel, musteri);
        
        servis.personelMusterileriniYazdir(personel);
        
     
        // müşteri adına hesap açma, hem vadesiz hem yatırım hesabı açıyoruz
        VadesizHesap vadesiz = servis.vadesizHesapAc(musteri);
        YatirimHesabi yatirim = servis.yatirimHesabiAc(musteri);

        // hesaba para yatırma, yatırım hesabına 5000 TL yatırıyorum
        servis.paraYatir(yatirim, 5000.0);

        // hesaplar arasında para transferi, yatırım hesabından vadesiz hesaba 3000 TL transfer ediyorum
        servis.paraTransferi(vadesiz, yatirim, 3000.0);

        // müşteriye kredi kartı tanımlama, 10000 TL limitli ve 1500 TL başlangıç borçlu kart oluşturuyorum
        KrediKarti kart = servis.krediKartiOlusturma(musteri, 10000.0, 1500.0);

        // kredi kartı borcu ödeme, vadesiz hesaptan 1500 TL ödüyorum, böylece borç sıfırlanacak
        servis.krediKartiBorcOde(vadesiz, kart, 1500.0);

        // gerekli şartlar sağlandığında hesap silme
        // önce vadesiz hesabın bakiyesi yatırım hesabına aktarıp sıfırlıyorum, çünkü bakiyeli hesabı silemeyiz
        servis.paraTransferi(yatirim, vadesiz, vadesiz.getBakiye());
        // bakiye 0 olduğu için artık hesabı silebiliriz
        servis.hesapSil(musteri, vadesiz);
    }
}
