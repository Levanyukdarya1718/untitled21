//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
    } catch (IOException e) {
        System.out.println(e.getMessage());
    }
    try (
            BufferedReader reader = new BufferedReader(new FileReader("source.txt"));
            BufferedWriter writer = new BufferedWriter(new FileWriter("result.txt"))
    ) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.length() > 10) {
                writer.write(line);
                writer.newLine();
            }
        }
    } catch (IOException e) {
        System.err.println(e.getMessage());
    }
}

