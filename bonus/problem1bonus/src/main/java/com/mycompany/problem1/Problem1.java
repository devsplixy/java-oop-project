package com.mycompany.problem1;

import co.casterlabs.rakurai.json.element.JsonString;
import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinUser;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;
import dev.webview.Webview;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Problem1 {
    static StudentManager manager = new StudentManager();

    interface Win32 extends StdCallLibrary {
        Win32 INSTANCE = Native.load("user32", Win32.class, W32APIOptions.DEFAULT_OPTIONS);

        WinDef.HWND FindWindow(String lpClassName, String lpWindowName);
        int GetWindowLong(WinDef.HWND hWnd, int nIndex);
        int SetWindowLong(WinDef.HWND hWnd, int nIndex, int dwNewLong);
        boolean GetWindowRect(WinDef.HWND hWnd, WinDef.RECT rect);
        boolean SetWindowPos(WinDef.HWND hWnd, WinDef.HWND hWndInsertAfter, int x, int y, int cx, int cy, int uFlags);
        boolean ShowWindow(WinDef.HWND hWnd, int nCmdShow);
        boolean ReleaseCapture();
        boolean PostMessage(WinDef.HWND hWnd, int msg, WinDef.WPARAM wParam, WinDef.LPARAM lParam);
        boolean SystemParametersInfo(int uiAction, int uiParam, WinDef.RECT pvParam, int fWinIni);
        int GetSystemMetrics(int nIndex);
        WinUser.HMONITOR MonitorFromWindow(WinDef.HWND hwnd, int dwFlags);
        boolean GetMonitorInfo(WinUser.HMONITOR hMonitor, WinUser.MONITORINFO lpmi);
    }

    interface DwmApi extends StdCallLibrary {
        DwmApi INSTANCE = Native.load("dwmapi", DwmApi.class);
        int DwmSetWindowAttribute(WinDef.HWND hwnd, int dwAttribute, IntByReference pvAttribute, int cbAttribute);
    }

    private static final int GWL_STYLE = -16;
    private static final int GWL_EXSTYLE = -20;

    private static final int WS_POPUP = 0x80000000;
    private static final int WS_VISIBLE = 0x10000000;
    private static final int WS_CLIPCHILDREN = 0x02000000;
    private static final int WS_MINIMIZEBOX = 0x00020000;
    private static final int WS_CAPTION = 0x00C00000;
    private static final int WS_THICKFRAME = 0x00040000;
    private static final int WS_BORDER = 0x00800000;
    private static final int WS_DLGFRAME = 0x00400000;
    private static final int WS_SYSMENU = 0x00080000;

    private static final int WS_EX_DLGMODALFRAME = 0x00000001;
    private static final int WS_EX_WINDOWEDGE = 0x00000100;
    private static final int WS_EX_CLIENTEDGE = 0x00000200;
    private static final int WS_EX_STATICEDGE = 0x00020000;

    private static final int SWP_NOZORDER = 0x0004;
    private static final int SWP_FRAMECHANGED = 0x0020;
    private static final int SW_MINIMIZE = 6;
    private static final int WM_CLOSE = 0x0010;
    private static final int WM_NCLBUTTONDOWN = 0x00A1;
    private static final int HTCAPTION = 2;
    private static final int SPI_GETWORKAREA = 0x0030;
    private static final int MONITOR_DEFAULTTONEAREST = 2;

    private static final int DWMWA_USE_IMMERSIVE_DARK_MODE = 20;
    private static final int DWMWA_WINDOW_CORNER_PREFERENCE = 33;
    private static final int DWMWA_BORDER_COLOR = 34;
    private static final int DWMWCP_DONOTROUND = 1;
    private static final int DWMWCP_ROUND = 2;
    private static final int DWMWA_COLOR_NONE = 0xFFFFFFFE;

    private static final String WINDOW_TITLE = "Student Grade Management";
    private static WinDef.HWND hwnd;
    private static boolean isMaximized = false;
    private static boolean isFullscreen = false;
    private static boolean wasMaximizedBeforeFullscreen = false;
    private static WinDef.RECT savedRect = null;

    private static WinDef.HWND getHwnd() {
        if (hwnd == null) {
            hwnd = Win32.INSTANCE.FindWindow(null, WINDOW_TITLE);
        }
        return hwnd;
    }

    private static void setWindowChrome(WinDef.HWND h, boolean rounded) {
        try {
            DwmApi.INSTANCE.DwmSetWindowAttribute(h, DWMWA_USE_IMMERSIVE_DARK_MODE, new IntByReference(1), 4);
            DwmApi.INSTANCE.DwmSetWindowAttribute(
                h,
                DWMWA_WINDOW_CORNER_PREFERENCE,
                new IntByReference(rounded ? DWMWCP_ROUND : DWMWCP_DONOTROUND),
                4
            );
            DwmApi.INSTANCE.DwmSetWindowAttribute(
                h,
                DWMWA_BORDER_COLOR,
                new IntByReference(rounded ? 0x001F1F1F : DWMWA_COLOR_NONE),
                4
            );
        } catch (Throwable ignored) {}
    }

    private static WinDef.RECT getMonitorRect(WinDef.HWND h, boolean fullMonitor) {
        try {
            WinUser.HMONITOR mon = Win32.INSTANCE.MonitorFromWindow(h, MONITOR_DEFAULTTONEAREST);
            if (mon != null) {
                WinUser.MONITORINFO mi = new WinUser.MONITORINFO();
                mi.cbSize = mi.size();
                if (Win32.INSTANCE.GetMonitorInfo(mon, mi)) {
                    return fullMonitor ? mi.rcMonitor : mi.rcWork;
                }
            }
        } catch (Throwable ignored) {}

        WinDef.RECT fallback = new WinDef.RECT();
        if (fullMonitor) {
            fallback.left = 0;
            fallback.top = 0;
            fallback.right = Win32.INSTANCE.GetSystemMetrics(0);
            fallback.bottom = Win32.INSTANCE.GetSystemMetrics(1);
            return fallback;
        }
        Win32.INSTANCE.SystemParametersInfo(SPI_GETWORKAREA, 0, fallback, 0);
        return fallback;
    }

    private static void applyRect(WinDef.HWND h, WinDef.RECT r) {
        Win32.INSTANCE.SetWindowPos(
            h, null,
            r.left, r.top,
            r.right - r.left, r.bottom - r.top,
            SWP_NOZORDER | SWP_FRAMECHANGED
        );
    }

    private static void setupFramelessWindow(int width, int height) {
        WinDef.HWND h = getHwnd();
        if (h == null) return;

        int style = Win32.INSTANCE.GetWindowLong(h, GWL_STYLE);
        style &= ~(WS_CAPTION | WS_THICKFRAME | WS_BORDER | WS_DLGFRAME | WS_SYSMENU);
        style |= (WS_POPUP | WS_VISIBLE | WS_MINIMIZEBOX | WS_CLIPCHILDREN);
        Win32.INSTANCE.SetWindowLong(h, GWL_STYLE, style);

        int exStyle = Win32.INSTANCE.GetWindowLong(h, GWL_EXSTYLE);
        exStyle &= ~(WS_EX_DLGMODALFRAME | WS_EX_WINDOWEDGE | WS_EX_CLIENTEDGE | WS_EX_STATICEDGE);
        Win32.INSTANCE.SetWindowLong(h, GWL_EXSTYLE, exStyle);

        setWindowChrome(h, true);

        WinDef.RECT workArea = getMonitorRect(h, false);
        int x = workArea.left + Math.max(0, (workArea.right - workArea.left - width) / 2);
        int y = workArea.top + Math.max(0, (workArea.bottom - workArea.top - height) / 2);

        Win32.INSTANCE.SetWindowPos(h, null, x, y, width - 1, height, SWP_NOZORDER | SWP_FRAMECHANGED);
        Win32.INSTANCE.SetWindowPos(h, null, x, y, width, height, SWP_NOZORDER | SWP_FRAMECHANGED);
    }

    public static void main(String[] args) throws Exception {
        // debug = false disables WebView2's built-in DevTools and Inspect menu
        Webview wv = new Webview(false);
        wv.setTitle(WINDOW_TITLE);
        wv.setSize(1180, 760);
        setupFramelessWindow(1180, 760);

        // Custom top bar & window controls
        wv.bind("winDrag", (arguments) -> {
            WinDef.HWND h = getHwnd();
            if (h != null && !isMaximized && !isFullscreen) {
                Win32.INSTANCE.ReleaseCapture();
                Win32.INSTANCE.PostMessage(h, WM_NCLBUTTONDOWN, new WinDef.WPARAM(HTCAPTION), new WinDef.LPARAM(0));
            }
            return new JsonString("ok");
        });

        wv.bind("winMinimize", (arguments) -> {
            WinDef.HWND h = getHwnd();
            if (h != null) Win32.INSTANCE.ShowWindow(h, SW_MINIMIZE);
            return new JsonString("ok");
        });

        wv.bind("winMaximize", (arguments) -> {
            WinDef.HWND h = getHwnd();
            if (h != null) {
                if (!isMaximized && !isFullscreen) {
                    savedRect = new WinDef.RECT();
                    Win32.INSTANCE.GetWindowRect(h, savedRect);
                    setWindowChrome(h, false);
                    applyRect(h, getMonitorRect(h, false));
                    isMaximized = true;
                } else {
                    isMaximized = false;
                    isFullscreen = false;
                    setWindowChrome(h, true);
                    if (savedRect != null) applyRect(h, savedRect);
                }
            }
            return new JsonString(isMaximized ? "max" : "normal");
        });

        wv.bind("winFullscreen", (arguments) -> {
            WinDef.HWND h = getHwnd();
            if (h != null) {
                if (!isFullscreen) {
                    wasMaximizedBeforeFullscreen = isMaximized;
                    if (!isMaximized) {
                        savedRect = new WinDef.RECT();
                        Win32.INSTANCE.GetWindowRect(h, savedRect);
                    }
                    setWindowChrome(h, false);
                    applyRect(h, getMonitorRect(h, true));
                    isFullscreen = true;
                    isMaximized = false;
                    return new JsonString("fullscreen");
                } else {
                    isFullscreen = false;
                    if (wasMaximizedBeforeFullscreen) {
                        setWindowChrome(h, false);
                        applyRect(h, getMonitorRect(h, false));
                        isMaximized = true;
                        return new JsonString("max");
                    } else {
                        setWindowChrome(h, true);
                        if (savedRect != null) applyRect(h, savedRect);
                        isMaximized = false;
                        return new JsonString("normal");
                    }
                }
            }
            return new JsonString("normal");
        });

        wv.bind("winClose", (arguments) -> {
            WinDef.HWND h = getHwnd();
            if (h != null) {
                Win32.INSTANCE.PostMessage(h, WM_CLOSE, new WinDef.WPARAM(0), new WinDef.LPARAM(0));
            }
            return new JsonString("ok");
        });

        // Original OOP logic bindings
        wv.bind("addStudent", (arguments) -> {
            try {
                String id = arguments.get(0).getAsString();
                String name = arguments.get(1).getAsString();
                int subjects = arguments.get(2).getAsNumber().intValue();
                String msg = manager.addStudent(id, name, subjects);
                return result(msg, msg.equals("Student added successfully!"));
            } catch (Exception e) {
                return result("Please enter a valid student ID, name, and subject count.", false);
            }
        });

        wv.bind("enterGrades", (arguments) -> {
            try {
                String id = arguments.get(0).getAsString();
                String raw = arguments.get(1).getAsString();
                if (raw == null || raw.trim().isEmpty()) {
                    return result("Please enter valid numeric grades.", false);
                }
                String[] parts = raw.split(",");
                float[] grades = new float[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    grades[i] = Float.parseFloat(parts[i].trim());
                }
                String msg = manager.enterGrades(id, grades);
                return result(msg, msg.equals("Grades saved successfully!"));
            } catch (Exception e) {
                return result("Please enter valid numeric grades.", false);
            }
        });

        wv.bind("calculateAverages", (arguments) -> {
            String msg = manager.calculateAllAverages();
            return result(msg, msg.equals("Averages calculated for all students!"));
        });

        wv.bind("searchStudent", (arguments) -> {
            String msg = manager.searchStudentInfo(arguments.get(0).getAsString());
            return result(msg, msg.startsWith("Student Found:"));
        });

        wv.bind("getStudents", (arguments) -> {
            StringBuilder sb = new StringBuilder();
            sb.append("{\"count\":").append(StudentManager.getNumberStudents()).append(",\"students\":[");
            for (int i = 0; i < manager.getStudents().size(); i++) {
                Student s = manager.getStudents().get(i);
                if (i > 0) sb.append(",");
                sb.append("{\"id\":\"").append(esc(s.getStudentID()))
                  .append("\",\"name\":\"").append(esc(s.getName()))
                  .append("\",\"subjects\":").append(s.getSubjects())
                  .append(",\"average\":").append(s.avgScore())
                  .append(",\"letter\":\"").append(s.getLetterGrade()).append("\"}");
            }
            sb.append("]}");
            return new JsonString(sb.toString());
        });

        InputStream is = Problem1.class.getResourceAsStream("/index.html");
        String html = new String(is.readAllBytes(), StandardCharsets.UTF_8);
        is.close();
        Path temp = Files.createTempFile("problem1-ui-", ".html");
        Files.write(temp, html.getBytes(StandardCharsets.UTF_8));
        temp.toFile().deleteOnExit();

        wv.loadURL(temp.toUri().toString());
        wv.run();
        wv.close();
    }

    private static JsonString result(String message, boolean ok) {
        return new JsonString("{\"ok\":" + ok + ",\"message\":\"" + esc(message) + "\"}");
    }

    private static String esc(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
    }
}