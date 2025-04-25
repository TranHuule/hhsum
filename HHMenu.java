package com.qlhh.ui;

import java.io.PrintWriter;
import java.util.Scanner;
import com.qlhh.control.HHControlAdd;
import com.qlhh.control.HHControlPrint;
import com.qlhh.control.HHControlSum;
import com.qlhh.database.MemoryHHDB;

public class HHMenu {
    private Scanner in;
    private PrintWriter out;
    private String prompt;
    private HHInAdd hhInAdd;
    private HHControlPrint hhControlPrint;
    private HHControlAdd hhControlAdd;
    private HHControlSum hhControlSum;

    public HHMenu() {
    }

    public HHMenu(PrintWriter out, Scanner in, String prompt) {
        this.out = out;
        this.in = in;
        this.prompt = prompt;
    }

    public HHMenu(PrintWriter out, Scanner in, String prompt, HHControlAdd hhControlAdd) {
        this(out, in, prompt);
        this.hhControlAdd = hhControlAdd;
    }

    public void setHHControlPrint(HHControlPrint hhControlPrint) {
        this.hhControlPrint = hhControlPrint;
    }

    public void setHHControlQuantity(HHControlSum hhControlSum) {
        this.hhControlSum = hhControlSum;
    }

    public void controlLoop() {
        out.println("go lenh \"help\" de duoc ho tro!!!");
        out.flush();
        while (true) {
            String command;
            out.print(prompt);
            out.flush();
            command = in.nextLine();

            // cat khoang trang 2 dau
            command = command.trim();

            if ("help".equalsIgnoreCase(command)) {
                help();
                continue;
            }

            if ("quit".equalsIgnoreCase(command)) {
                break;
            }

            if ("add".equalsIgnoreCase(command)) {
                add();
                continue;
            }

            if ("pALL".equalsIgnoreCase(command)) {
                printALLHH();
                continue;
            }

            if ("sum".equalsIgnoreCase(command)) {
                sum();
                continue;
            }

            out.println("Lệnh không hợp lệ. Gõ \"help\" để xem hướng dẫn.");
            out.flush();
        }
    }

    private void printALLHH() {
        hhControlPrint.printHH();
    }

    private void add() {
        hhControlAdd.add();
    }

    private void sum() {
        hhControlSum.xuLiThongTin();
    }

    private void help() {
        out.println("~~~~~~~~Help Menu~~~~~~~~");
        out.flush();
        out.println("[HELP] hướng dẫn sử dụng phần mềm");
        out.flush();
        out.println("[ADD] thêm mới một hàng hóa");
        out.flush();
        out.println("[REMOVE] xóa một hàng hóa");
        out.flush();
        out.println("[PRINT] in tất cả hàng hóa");
        out.flush();
        out.println("[QUIT] thoát khỏi phần mềm");
        out.flush();
        out.println("[SEARCH] để tìm kiếm thực phẩm 1 tuần nữa hết hạn");
        out.flush();
        out.println("[QUANTITY] tổng số lượng hàng hóa");
        out.flush();
        out.println("[UPDATE] để cập nhật hàng hóa");
        out.flush();
        out.println("~~~~~~~~Help Menu~~~~~~~~");
        out.flush();
    }
}