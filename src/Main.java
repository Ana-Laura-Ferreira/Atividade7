public class Main {
    public static void main(String[] args){
        Bebida cafe = new Cafe();
        Bebida cafeComLeiteExtra = new LeiteExtraDecorator(cafe);
        System.out.println(cafeComLeiteExtra.getDescricao());
        System.out.println("Preço: R$ " + cafeComLeiteExtra.getPreco());

        System.out.println();

        Bebida capuccino = new Capuccino();
        Bebida capuccinoComExtras = new ChantillyDecorator(new CanelaDecorator(capuccino));
        System.out.println(capuccinoComExtras.getDescricao());
        System.out.println("Preço: R$ " + capuccinoComExtras.getPreco());

        System.out.println();

        Bebida chocolateQuente = new ChocolateQuente();
        Bebida chocolateQuenteComExtras = new LeiteExtraDecorator(new ChantillyDecorator(new CaldaChocolateDecorator(chocolateQuente)));
        System.out.println(chocolateQuenteComExtras.getDescricao());
        System.out.println("Preço: R$ " + chocolateQuenteComExtras.getPreco());
    }
}
