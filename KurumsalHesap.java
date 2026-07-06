public class KurumsalHesap extends BankaHesabi{
    protected double islemUcreti;
    public KurumsalHesap(String hesapNo,double bakiye,int gunlukLimit,double islemUcreti){
        super( hesapNo, bakiye, gunlukLimit);
        this.islemUcreti=islemUcreti;
    }

    @Override
    public void paraTransferEt(double tutar)throws TransferException {
        super.paraTransferEt(tutar);
        double yeniTutar=tutar+=islemUcreti;
        if (yeniTutar >= bakiye){
            throw new IllegalArgumentException("Tutar bakiyeden büyük oldu");
        }
        double yeniBakiye=bakiye-=yeniTutar;
        System.out.println("kalan bakiye : " + yeniBakiye);
    }
}
