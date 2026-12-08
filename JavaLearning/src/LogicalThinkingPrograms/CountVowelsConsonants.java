package LogicalThinkingPrograms;

public class CountVowelsConsonants {
	public static void main(String[] args) {
		String Word = "Java Learning";
		int vowels = 0, consonants = 0;
		Word = Word.toLowerCase();
		
		for(int i = 0; i < Word.length(); i++) {
			char ch = Word.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				vowels++;
			} else {
				consonants++;
			}
		}
		System.out.println("Vowels Count: " + vowels);
		System.out.println("Consonants Count: " + consonants);
	}
}
