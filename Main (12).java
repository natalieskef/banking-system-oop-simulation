//NATALI ISKEIF 240411900
public class Main {
    public static void main(String[] args) {
        BankaHesabi bankaHesabi=new BankaHesabi("516789",500,70);
        KurumsalHesap kurumsalHesap=new KurumsalHesap("516789",500,70,30);
        try {
            bankaHesabi.paraTransferEt(50);
        }catch (TransferException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Transfer süreci bitti");
        }
        try {
            bankaHesabi.paraTransferEt(90);
        }catch (TransferException e){
            e.getMessage();
        }finally {
            System.out.println("Transfer süreci bitti");
        }
        try {
            kurumsalHesap.paraTransferEt(50);
        }catch (TransferException e){
            e.getMessage();
        }finally {
            System.out.println("Transfer süreci bitti");
        }
    }
}