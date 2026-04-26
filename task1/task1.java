public class task1 {

    public static void main(String[] args)
    {
        int n1 = Integer.parseInt(args[0]);
        int m1 = Integer.parseInt(args[1]);

        int n2 = Integer.parseInt(args[2]);
        int m2 = Integer.parseInt(args[3]);

        String Path1 = getPath(n1, m1);
        String Path2 = getPath(n2, m2);

        System.out.print(Path1 + Path2);
    }



    private static String getPath(int n, int m)
    {
        String path = "";
        int current = 1;

        while(true)
        {
            path = path + current;
            current += m-1;

            while (current > n)
            {
                current = current - n;
            }
            if (current == 1)
                break;
        }

        return path;
    }
}