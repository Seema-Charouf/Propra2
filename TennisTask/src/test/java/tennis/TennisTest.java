package tennis;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;


public class TennisTest {

  @Test
  void test1_noScore() {
    //Arrange
    TennisGame game = new TennisGameImpl("Bruce", "Alfred");
    //Act
    String none = game.score();
    //Assert
    assertThat(none).isEqualTo("Love-All");
  }

  @Test
  void test2_firstPointAlfred() {
    //Arrange
    TennisGame game = new TennisGameImpl("Bruce", "Alfred");
    //Act
    game.point("Alfred");
    String firstPoint = game.score();
    //Assert
    assertThat(firstPoint).isEqualTo("Love-Fifteen");
  }

  @Test
  void test3_nextPointAlfred() {
    //Arrange
    TennisGame game = new TennisGameImpl("Bruce", "Alfred");
    //Act
    game.point("Alfred");
    game.point("Alfred");
    game.point("Alfred");
    String nextPoint = game.score();
    //Assert
    assertThat(nextPoint).isEqualTo("Love-Forty");
  }

  @Test
  void test4_firstPointBruce() {
    //Arrange
    TennisGame game = new TennisGameImpl("Bruce", "Alfred");
    //Act
    game.point("Alfred");
    game.point("Alfred");
    game.point("Alfred");
    game.point("Bruce");
    String firstPoint = game.score();
    //Assert
    assertThat(firstPoint).isEqualTo("Fifteen-Forty");
  }

  @Test
  void test5_nextPoint() {
    //Arrange
    TennisGame game = new TennisGameImpl("Bruce", "Alfred");
    //Act
    game.point("Alfred");
    game.point("Alfred");
    game.point("Alfred");
    game.point("Bruce");
    game.point("Bruce");
    game.point("Bruce");
    String nextPoint = game.score();
    //Assert
    assertThat(nextPoint).isEqualTo("Deuce");

  }

  @Test
  void test6_nextPoint() {
    //Arrange
    TennisGame game = new TennisGameImpl("Bruce", "Alfred");
    //Act
    game.point("Alfred");
    game.point("Alfred");
    game.point("Alfred");
    game.point("Bruce");
    game.point("Bruce");
    game.point("Bruce");

    game.point("Bruce");
    String nextPoint = game.score();
    //Assert
    assertThat(nextPoint).isEqualTo("Advantage Bruce");


  }
  @Test
  void test7_nextPoint() {
    //Arrange
    TennisGame game = new TennisGameImpl("Bruce", "Alfred");
    //Act
    game.point("Alfred");
    game.point("Alfred");
    game.point("Alfred");
    game.point("Bruce");
    game.point("Bruce");
    game.point("Bruce");

    game.point("Bruce");
    game.point("Alfred");
    String nextPoint = game.score();
    //Assert
    assertThat(nextPoint).isEqualTo("Deuce");
  }

  @Test
  void test8_nextPoint() {
    //Arrange
    TennisGame game = new TennisGameImpl("Bruce", "Alfred");
    //Act
    game.point("Alfred");
    game.point("Alfred");
    game.point("Alfred");
    game.point("Bruce");
    game.point("Bruce");
    game.point("Bruce");

    game.point("Bruce");
    game.point("Alfred");
    game.point("Alfred");
    String nextPoint = game.score();
    //Assert
    assertThat(nextPoint).isEqualTo("Advantage Alfred");
  }

  @Test
  void test9_nextPoint() {
    //Arrange
    TennisGame game = new TennisGameImpl("Bruce", "Alfred");
    //Act
    game.point("Alfred");
    game.point("Alfred");
    game.point("Alfred");
    game.point("Bruce");
    game.point("Bruce");
    game.point("Bruce");

    game.point("Bruce");
    game.point("Alfred");
    game.point("Alfred");

    game.point("Alfred");
    String nextPoint = game.score();
    //Assert
    assertThat(nextPoint).isEqualTo("Game Alfred");

  }
}
