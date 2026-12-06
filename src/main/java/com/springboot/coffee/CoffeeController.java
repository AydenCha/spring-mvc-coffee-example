package com.springboot.coffee;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/v1/coffees")
public class CoffeeController {

    // 업로드한 파일을 저장할 폴더: 애플리케이션을 실행한 폴더(프로젝트 폴더) 아래 uploads
    private static final Path UPLOAD_DIR = Path.of("uploads");

    // GET /v1/coffees/upload: 업로드 폼 화면
    @GetMapping("/upload")
    public String getUploadForm() {
        return "uploadForm";
    }

    // POST /v1/coffees/upload: 파일 하나 업로드
    @PostMapping("/upload")
    public String uploadCoffeeImage(@RequestParam("coffeeName") String coffeeName,
                                    @RequestParam("image") MultipartFile file,
                                    Model model) throws IOException {
        // 1. 클라이언트가 보낸 원래 파일 이름
        String fileName = file.getOriginalFilename();

        // 2. 저장할 경로: uploads/파일이름
        Path savePath = UPLOAD_DIR.resolve(fileName);

        // 3. uploads 폴더가 없으면 만듭니다.
        Files.createDirectories(UPLOAD_DIR);

        // 4. 받은 파일을 저장 경로에 씁니다.
        file.transferTo(savePath);

        System.out.println("# saved: " + savePath.toAbsolutePath() + " (" + file.getSize() + " bytes)");

        model.addAttribute("coffeeName", coffeeName);
        model.addAttribute("fileName", fileName);
        return "uploadResult";
    }

    // POST /v1/coffees/upload/multiple: 파일 여러 개 업로드
    @PostMapping("/upload/multiple")
    public String uploadMultiple(@RequestParam("coffeeName") String coffeeName,
                                 @RequestParam("images") List<MultipartFile> files,
                                 Model model) throws IOException {
        List<String> fileNames = new ArrayList<>();
        Files.createDirectories(UPLOAD_DIR);

        for (MultipartFile file : files) {
            if (!file.isEmpty()) { // 선택하지 않은 빈 파일 칸은 건너뜁니다.
                String fileName = file.getOriginalFilename();
                file.transferTo(UPLOAD_DIR.resolve(fileName));
                fileNames.add(fileName);
            }
        }

        model.addAttribute("coffeeName", coffeeName);
        model.addAttribute("fileNames", fileNames);
        return "uploadResultMulti";
    }

    // GET /v1/coffees/images/{file-name}: 업로드한 파일 내려받기
    @GetMapping("/images/{file-name}")
    public ResponseEntity<Resource> downloadImage(@PathVariable("file-name") String fileName) {
        Path filePath = UPLOAD_DIR.resolve(fileName);
        if (!Files.exists(filePath)) {
            return ResponseEntity.notFound().build(); // 파일이 없으면 404
        }

        Resource resource = new FileSystemResource(filePath);

        // 파일 이름의 확장자로 Content-Type을 정합니다(.png -> image/png). 모르면 바이너리 파일 형식.
        MediaType mediaType = MediaTypeFactory.getMediaType(fileName)
                .orElse(MediaType.APPLICATION_OCTET_STREAM);

        // Content-Disposition: attachment; filename=... (한글 이름도 깨지지 않게 UTF-8로)
        ContentDisposition disposition = ContentDisposition.attachment()
                .filename(fileName, StandardCharsets.UTF_8)
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
                .contentType(mediaType)
                .body(resource);
    }
}
