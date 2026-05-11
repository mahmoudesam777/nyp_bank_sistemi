package com.bank.app.cards;

import java.util.Random;


// KrediKartı sınıfı, müşterilere tanımlanan kredi kartlari temsil ediyor
public class KrediKarti {
    // kartın özellikleri (fields private olarak oluşturdum)
    private String kartNumarasi;
    private double limit;
    private double guncelBorc;
    // kullanılabilir limit, limit ile güncel borç arasındaki fark olarak hesaplaniyor
    private double kullanilabilirLimit;


    // KrediKartı'nın constructor'ı, yeni bir kart oluşturmak için, limit ve güncel borç parametreleri kullanır
    public KrediKarti(double limit, double guncelBorc) {
        // limit ve borcu parametrelerden atıyorum
        this.limit = limit;
        this.guncelBorc = guncelBorc;
        // ardından kullanılabilir limiti hesaplayıp atıyorum
        this.kullanilabilirLimit = limit - guncelBorc;

        // Random nesnesi oluşturuyorum, sonra ona kullanarak rastgele bir kart numarası oluşturuyorum
        Random randomNesnesi = new Random();
        // kart numarası için StringBuilder oluştur
        StringBuilder kartNumarasiStringBuilder = new StringBuilder();
        // bu döngü içinde her iterasiyonda rastgele bir sayı üretip, string builder'a ekliyorum
        for (int i = 0; i < 16; i++) {
            kartNumarasiStringBuilder.append(randomNesnesi.nextInt(10));
            // her 4 rakamdan sonra bir tire ekliyorum, son grup hariç (XXXX-XXXX-XXXX-XXXX formatı için)
            if ((i + 1) % 4 == 0 && i != 15) {
                kartNumarasiStringBuilder.append("-");
            }
        }
        // Ardından bu string builder'daki sayıları birleştirip, kart numarasına atıyorum, toString method kullanarak
        this.kartNumarasi = kartNumarasiStringBuilder.toString();
    }

    // kartın numarası getter method, dışardan erişebilmek için
    public String getKartNumarasi() { 
        return kartNumarasi; 
    }

    // kartın numarası setter method, dışardan değiştirmek için
    public void setKartNumarasi(String kartNumarasi) { 
        this.kartNumarasi = kartNumarasi; 
    }

    // limit getter method, dışardan erişebilmek için
    public double getLimit() { 
        return limit; 
    }

    // limit setter method, dışardan değiştirmek için
    public void setLimit(double limit) { 
        this.limit = limit;
    }

    // güncel borç getter method, dışardan erişebilmek için
    public double getGuncelBorc() { 
        return guncelBorc; 
    } 

    // güncel borç setter method, dışardan değiştirmek için
    public void setGuncelBorc(double guncelBorc) { 
        this.guncelBorc = guncelBorc; 
    }

    // kullanılabilir limit getter method, dışardan erişebilmek için
    public double getKullanilabilirLimit() { 
        return kullanilabilirLimit; 
    }

    // kullanılabilir limit setter method, dışardan değiştirmek için
    public void setKullanilabilirLimit(double kullanilabilirLimit) { 
        this.kullanilabilirLimit = kullanilabilirLimit; 
    }


    // to string, kartın bilgileri yazdırmak için (kart numarası, limit, borç ve kullanılabilir limit)
    // override yaptım bu şekilde eğer metodun ismi yanlış yazsak java bize bir hata verir
    @Override
    public String toString() {
        return "Kart No: " + kartNumarasi +
               ", Limit: " + limit + " TL" +
               ", Güncel Borç: " + guncelBorc + " TL" +
               ", Kullanılabilir Limit: " + kullanilabilirLimit + " TL";
    }
}
