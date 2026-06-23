package tennis;

public class TennisGameImpl implements TennisGame {
  private final String player1;
  private final String player2;

  public TennisGameImpl(String player1, String player2) {
    this.player1 = player1;
    this.player2 = player2;
  }

  int player1Point = 0;
  int player2Point = 0;

  private static final String[] scores = { "Love", "Fifteen", "Thirty", "Forty" }; // 0, 1, 2, 3
  public static String getScore(int playerScore) {
    return scores[playerScore]; // index ist point; gib mir das score an index 2 z. b
  }

  public static String getName(int player1Point, int player2Point) {
    if (player1Point > player2Point ) {
      return "Bruce";
    } else {
      return "Alfred";
    }
  }

  @Override
  public String score() {
    String erg = "";
    //Gewinn
    if (player1Point > 3 && player1Point - player2Point > 1) {
      return "Game " + getName(player1Point, player2Point);
    } else if (player2Point > 3 && player2Point - player1Point > 1) {
      return "Game " + getName(player1Point, player2Point);
    }
    //Deuce und Advantage
    if (player1Point > 2 && player2Point > 2) {
      if (player1Point == player2Point) {
        return "Deuce";
      } else {
        return "Advantage " + getName(player1Point, player2Point);
      }
    }

    //All
    erg = getScore(player1Point); // gib mir das score und speichere es in erg
    erg += "-"; // füge '-' hinzu
    if (player1Point == player2Point) {
      erg += "All";
    } else {
      erg += getScore(player2Point); // füge Player2Point zu Player1Point mit '-' hinzu
    }
    return erg;
  }

  @Override
  public void point(String playerName) {
    if (playerName.equals(player1)) {
      player1Point++;
    } else {
      player2Point++;
    }
  }
}
