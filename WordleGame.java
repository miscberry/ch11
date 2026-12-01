public class WordleGame{
    
    private int guesses;
    private boolean solved;
    private String secret;
    
    WordleGame(String s) {
	guesses = 6;
	solved = false;
	secret = s;
    }
    
    public int getGuessesLeft() {
	return guesses;
    }
    
    public boolean isSolved() {
	return solved;
    }
    
    public boolean isOver() {
	return guesses == 0 || solved;
    }
    
    public String guess(String word) {
	if (isOver() ) return "GAME OVER";
	
	String pattern = "";
	for (int i = 0; i < word.length(); i++) {
	    if (word.charAt(i) == secret.charAt(i) ) pattern += "G";
	    else if (secret.contains(word.substring(i, i + 1) ) ) pattern += "Y";
	    else pattern += "-";
	}
	guesses--;
	if (word.equals(secret) ) solved = true;
	return pattern;
    }
}
