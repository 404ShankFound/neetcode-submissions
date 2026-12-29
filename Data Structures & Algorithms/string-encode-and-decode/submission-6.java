class Solution {

    // Converts a list of strings into a single encoded string.
    public String encode(List<String> strs) {

        // StringBuilder allows us to append characters and strings.
        StringBuilder enc = new StringBuilder();

        // Encode each string using the format: #length@string
        for (String s : strs) {

            // Mark the beginning of a new encoded entry.
            // '#' uses single quotes because it is a character.
            enc.append('#');

            // Store the number of characters in the original string.
            enc.append(s.length());

            // Separate the length from the actual string.
            enc.append('@');

            // Append the actual string, including any special characters.
            enc.append(s);
        }

        // Convert the StringBuilder into a String and return it.
        // Example: ["cat", "hi"] becomes "#3@cat#2@hi".
        return enc.toString();
    }

    // Converts the encoded string back into the original list of strings.
    // Assumes the input was produced by encode().
    public List<String> decode(String str) {

        // Stores the decoded strings.
        List<String> dec = new ArrayList<>();

        // Points to the '#' at the beginning of the current entry.
        // Being local, i starts at 0 every time decode() is called.
        int i = 0;

        // Continue until all encoded entries have been processed.
        while (i < str.length()) {

            // The length begins immediately after '#'.
            int j = i + 1;

            // Move j until it reaches '@', which marks the end
            // of the length. This also handles multi-digit lengths.
            while (str.charAt(j) != '@') {
                j++;
            }

            // Extract the digits between '#' and '@'.
            // substring(begin, end) includes begin but excludes end.
            // Convert those digits into an integer.
            int len = Integer.parseInt(str.substring(i + 1, j));

            // The actual string begins immediately after '@'.
            int start = j + 1;

            // Read exactly len characters and add them to the result.
            // '#' and '@' inside the original string cause no problems,
            // because we use its length instead of searching for delimiters.
            // If len is 0, substring(start, start) gives an empty string.
            dec.add(str.substring(start, start + len));

            // Skip the string we just extracted.
            // This points to the next entry's '#' or the end of the input.
            i = start + len;
        }

        // Return the reconstructed list.
        return dec;
    }
}