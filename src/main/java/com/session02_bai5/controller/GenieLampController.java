package com.session02_bai5.controller;

import com.session02_bai5.exception.InvalidWishException;
import com.session02_bai5.exception.WishLimitExceededException;
import com.session02_bai5.model.WishRecord;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/genie")
public class GenieLampController {

    private static final int MAX_WISHES = 3;
    private static final String WISH_JOB = "WISH_JOB";
    private static final String WISH_SKILL = "WISH_SKILL";
    private static final String WISH_LUCK = "WISH_LUCK";
    private static final String SUCCESS = "SUCCESS";
    private static final String REJECTED = "REJECTED";
    private static final String MESSAGE_KEY = "message";
    private static final String WISHES_REMAINING_KEY = "wishesRemaining";
    private static final Random random = new Random();

    private int wishCount = 0;
    private final List<WishRecord> history = new ArrayList<>();

    // ── Helper: kiểm tra còn lượt không ──
    private void checkWishLimit(String wishType) {
        if (wishCount >= MAX_WISHES) {
            history.add(new WishRecord(wishType, REJECTED,
                    "Thần đèn đã hết lượt ước!"));
            throw new WishLimitExceededException(
                    "Thần đèn đã hết lượt ước! Bạn đã dùng hết " + MAX_WISHES + " điều ước.");
        }
    }

    // ── ĐIỀU ƯỚC 1: Xin việc tốt hơn (POST) ──
    @PostMapping("/wish/job")
    public ResponseEntity<Map<String, String>> wishForJob(
            @RequestBody Map<String, String> request) {

        String currentJob = request.get("currentJob");
        String desiredField = request.get("desiredField");

        if (currentJob == null || currentJob.isBlank()) {
            throw new IllegalArgumentException(
                    "Thiếu trường 'currentJob'! Thần đèn cần biết bạn đang làm gì.");
        }
        if (desiredField == null || desiredField.isBlank()) {
            throw new IllegalArgumentException(
                    "Thiếu trường 'desiredField'! Thần đèn cần biết bạn muốn làm gì.");
        }
        if (desiredField.toLowerCase().contains("giàu")
                || desiredField.toLowerCase().contains("tiền tỷ")) {
            history.add(new WishRecord(WISH_JOB, REJECTED,
                    "Điều ước bị từ chối: không thể ước giàu có ngay lập tức!"));
            throw new InvalidWishException(
                    "Thần đèn không thể làm bạn giàu có ngay! "
                            + "Nhưng có thể giúp bạn tìm việc tốt hơn.");
        }

        checkWishLimit(WISH_JOB);
        wishCount++;

        String result = " Điều ước thành công! Từ '" + currentJob
                + "', thần đèn sẽ giúp bạn trở thành chuyên gia "
                + desiredField + " trong 6 tháng tới!";
        history.add(new WishRecord(WISH_JOB, SUCCESS, result));

        return new ResponseEntity<>(
                Map.of(MESSAGE_KEY, result,
                        WISHES_REMAINING_KEY, String.valueOf(MAX_WISHES - wishCount)),
                HttpStatus.CREATED
        );
    }

    // ── ĐIỀU ƯỚC 2: Học kỹ năng mới (POST) ──
    @PostMapping("/wish/skill")
    public ResponseEntity<Map<String, String>> wishForSkill(
            @RequestBody Map<String, String> request) {

        String skill = request.get("skill");

        if (skill == null || skill.isBlank()) {
            throw new IllegalArgumentException(
                    "Thiếu trường 'skill'! Bạn muốn học kỹ năng gì?");
        }

        checkWishLimit(WISH_SKILL);
        wishCount++;

        String result = " Điều ước thành công! Thần đèn ban cho bạn khả năng "
                + "học '" + skill + "' siêu tốc. Thành thạo trong 30 ngày!";
        history.add(new WishRecord(WISH_SKILL, SUCCESS, result));

        return new ResponseEntity<>(
                Map.of(MESSAGE_KEY, result,
                        WISHES_REMAINING_KEY, String.valueOf(MAX_WISHES - wishCount)),
                HttpStatus.CREATED
        );
    }

    // ── ĐIỀU ƯỚC 3: Xin may mắn ngẫu nhiên (GET) ──
    @GetMapping("/wish/luck")
    public ResponseEntity<Map<String, String>> wishForLuck() {

        checkWishLimit(WISH_LUCK);
        wishCount++;

        List<String> luckMessages = List.of(
                " Hôm nay bạn sẽ gặp cơ hội việc làm bất ngờ!",
                " Dự án tiếp theo của bạn sẽ thành công rực rỡ!",
                " Sếp sẽ tăng lương cho bạn tuần này!",
                " Một người mentor tuyệt vời sẽ xuất hiện!"
        );

        String lucky = luckMessages.get(random.nextInt(luckMessages.size()));
        history.add(new WishRecord(WISH_LUCK, SUCCESS, lucky));

        return new ResponseEntity<>(
                Map.of(MESSAGE_KEY, lucky,
                        WISHES_REMAINING_KEY, String.valueOf(MAX_WISHES - wishCount)),
                HttpStatus.OK
        );
    }

    // ── LỊCH SỬ điều ước (GET) ──
    @GetMapping("/history")
    public ResponseEntity<Map<String, Object>> getHistory() {
        return new ResponseEntity<>(
                Map.of("totalWishesUsed", wishCount,
                        WISHES_REMAINING_KEY, MAX_WISHES - wishCount,
                        "history", history),
                HttpStatus.OK
        );
    }

    // ── RESET thần đèn (DELETE) ──
    @DeleteMapping("/reset")
    public ResponseEntity<Map<String, String>> resetGenie() {
        wishCount = 0;
        history.clear();
        return new ResponseEntity<>(
                Map.of(MESSAGE_KEY, " Thần đèn đã reset! Bạn có thêm 3 điều ước mới."),
                HttpStatus.OK
        );
    }
}