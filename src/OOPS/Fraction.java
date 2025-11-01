package OOPS;

public class Fraction {
    public static int gcd(int num , int dem){
        int min = Math.min(num,dem);
        for (int i=min;i>=1;i--){
            if(num%i==0 && dem%i==0) return i;
        }
        return min;
    }
    public static class fraction {
        int num;
        int dem;

        public fraction(int num, int dem) {
            this.num = num;
            this.dem = dem;
            simplify();
        }

        public void simplify() {
            int HCF = gcd(num,dem);
            num /= HCF;
            dem /= HCF;
        }
    }
    public static void main(String[] args) {
        fraction F1 = new fraction(35,28);
        System.out.println(F1.num+"/"+F1.dem);
        F1.simplify();
        System.out.println(F1.num+"/"+F1.dem);

    }
}
