package com.bank.app.accounts;



// YatırımHesabı sınıfı BankaHesabı sınıfından miras alır
public class YatirimHesabi extends BankaHesabi {
    // hesap türünü tutacak field private olarak
    private String hesapTuru;

    // YatırımHesabı'nın constructor'ı, yeni bir yatırım hesabı oluşturmak için, bakiye parametresi alır
    public YatirimHesabi(double bakiye) {
        // Ata sınıfın constructor'ını çağır, IBAN orda oluşturulacak
        super(bakiye);
        // hesap türünü sabit olarak atıyorum
        this.hesapTuru = "Yatırım Hesabı";
    }

 
    // para ekle method, hesaba para yatırmak için kullanıyoruz
    public void paraEkle(double miktar) {
        // mevcut bakiyeye miktarı ekliyorum
        this.setBakiye(this.getBakiye() + miktar);
        // ardından işlemin gerçekleştiğini bildiriyorum
        System.out.println(miktar + " TL hesaba eklendi. Yeni bakiye: " + this.getBakiye() + " TL");
    }

 
    // para çek method, hesaptan para çekmek için, ama Önce bakiye kontrolü yapıyorum
    public void paraCek(double miktar) {
        // eğer bakiye yetersizse hata mesajı veriyorum
        if (this.getBakiye() < miktar) {
            System.out.println("Yetersiz bakiye, para çekme işlemi gerçekleştirilemedi.");
            return;
        }
        // bakiyeden miktarı düşüyorum
        this.setBakiye(this.getBakiye() - miktar);
        // ardından işlemin gerçekleştiğini bildiriyorum
        System.out.println(miktar + " TL hesaptan çekildi. Yeni bakiye: " + this.getBakiye() + " TL");
    }

    // hesap türü getter method, dışardan erişbilmek için
    public String getHesapTuru() { 
        return hesapTuru; 
    }
    
    // hesap türü setter method, dışardan değiştirmek için
    public void setHesapTuru(String hesapTuru) { 
        this.hesapTuru = hesapTuru;
    }

    // to string, yatırım hesabın bilgileri yazdırmak için, ata sınıfın toString'i ile birleştiriyorum
    // override yaptım bu şekilde eğer metodun ismi yanlış yazsak java bize bir hata verir
    @Override
    public String toString() {
        return hesapTuru + " - " + super.toString();
    }
}
