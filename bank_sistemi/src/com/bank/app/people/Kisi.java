package com.bank.app.people;


public class Kisi {

    // kişinin özellikleri (fields private olarak oluşturdum)
    private String ad;
    private String soyad;
    private String email;
    private int telefonNumarasi;

    // kişinin constructor'ı, yeni bir kişi nesnesi oluşturmak için
    public Kisi(String ad, String soyad, String email, int telefonNumarasi) {
        this.ad = ad;
        this.soyad = soyad;
        this.email = email;
        this.telefonNumarasi = telefonNumarasi;
    }

    // kişinin adı getter method, dışardan erişebilmek için
    public String getAd() {
        return ad;
    }

    // kişinin adı setter method, dışardan değiştirmek için
    public void setAd(String ad) {
        this.ad = ad;
    }


    // kişinin soyadı getter method, dışardan erişebilmek için
    public String getSoyad() {
        return soyad;
    }

    // kişinin soyadı setter method, dışardan değiştirmek için
    public void setSoyad(String soyad) { 
        this.soyad = soyad; 
    }


    // kişinin emaili getter method, dışardan erişebilmek için
    public String getEmail() { 
        return email; 
    }

    // kişinin emaili setter method, dışardan değiştirmek için
    public void setEmail(String email) {
        this.email = email; 
    }


    // kişinin telefon numarası getter method, dışardan erişebilmek için
    public int getTelefonNumarasi() { 
        return telefonNumarasi; 
    }

    // kişinin telefon numarası setter method, dışardan değiştirmek için
    public void setTelefonNumarasi(int telefonNumarasi) { 
        this.telefonNumarasi = telefonNumarasi; 
    }

   // to string, kişinin bilgileri yazdırmak için, ayrıca toString method Object sınıfında olduğu için
   // override yaptım bu şekilde eğer metodun ismi yanlış yazsak java bize bir hata verir
    @Override
    public String toString() {
        return "Ad: " + ad + " " + soyad +
               ", Email: " + email +
               ", Telefon: " + telefonNumarasi;
    }
}
