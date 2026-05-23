ArrayList<String>  yaziler = new ArrayList<>();
ArrayList<Integer>  sayilar2 = new ArrayList<>();

void main() {
    int[] sayilar = new int[30];

    for (int i = 0; i<30 ; i++){
        sayilar[i] = i*2;
    }

    for (int i = 0; i < sayilar.length; i++) {
        System.out.println(sayilar[i]);
    }
    yaziler.add("elma");
    yaziler.add("armut");
    yaziler.add("Muz");

    sayilar2.add(10);
    sayilar2.add(20);
    sayilar2.add(30);

    for (Integer gecici : sayilar2){
        System.out.println("..:"+gecici);
    }

}
