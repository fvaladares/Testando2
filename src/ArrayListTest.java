
public class Musica {
    String nome;
    String artista;

    public Musica(String nome, String artista) {
        this.nome = nome;
        this.artista = artista;
    }

    @Override
    public String toString() {
        return "Musica{" +
                "artista='" + artista + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}

void main() {

    ArrayList<Musica> playList = new ArrayList<>();
    playList.add(new Musica("I wish you where here", "Pink Floyd"));
    playList.add(new Musica("The number of the beast", "Iron maiden"));
    playList.add(new Musica("Roots blod roots", "Sepultura"));
    playList.add(new Musica("Black", "Pearl Jam"));

    playList.forEach(musica -> System.out.println(musica)
    );

    System.out.println("\n\n-------------------------\n\n");

    for (int i = 0; i < playList.size(); i++) {
        Musica m = playList.get(i);
        if (m.nome.equalsIgnoreCase("i wish you where here")) {
            playList.remove(i);
        }
    }
    System.out.println("\n\n-------------------------\n\n");

    playList.forEach(musica -> {
                System.out.println(musica);
            }
    );
}