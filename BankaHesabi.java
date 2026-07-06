public class BankaHesabi {
    private String hesapNo;
    protected double bakiye;
    protected int gunlukLimit;
    public BankaHesabi( String hesapNo,double bakiye,int gunlukLimit){
        this.hesapNo=hesapNo;
        this.bakiye=bakiye;
        this.gunlukLimit=gunlukLimit;
    }
    public void paraTransferEt(double tutar)throws TransferException{
        if (tutar<=0){
            throw new IllegalArgumentException("Negatif deger girdiniz");
        }
        if (gunlukLimit>=bakiye){
            throw new IllegalArgumentException("limit bakiyeden büyük");
        }
        if (tutar>=gunlukLimit){
            throw new IllegalArgumentException("Tutar günlük limitten büyüktür");
        }
        double yeniBakiye=bakiye-=tutar;
        System.out.println("kalan bakiye : " + yeniBakiye);
    }

    public String getHesapNo() {
        return hesapNo;
    }
}
