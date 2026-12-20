# Лабораторийн ажил №15 — Git workflow, PR review ба CI

**Оюутан:** М.Наранбат  
**Оюутны код:** B242270801  
**Ажиллах хэлбэр:** Ганцаарчилсан

## Орчны хувилбар

```text
openjdk version "17.0.21.1" 2026-11-17
Apache Maven 3.9.15
```

Дээрх хувилбарын гаралт `results/versions.txt` файлд хадгалагдсан. Энэ нь GitHub Actions-ийн Ubuntu runner дээрх орчны мэдээлэл бөгөөд миний компьютероос авсан локал гаралт биш.

## Төслийн бүтэц

- `src/main/java/mn/edu/must/sqat/Calculator.java` — add, subtract, multiply, divide, percentOf функцүүд.
- `src/test/java/mn/edu/must/sqat/CalculatorTest.java` — JUnit 5 нэгжийн тестүүд.
- `pom.xml` — Checkstyle, Surefire, JaCoCo-ийн тохиргоо.
- `checkstyle.xml` — кодын хэв маягийн дүрмүүд.
- `.github/workflows/ci.yml` — GitHub Actions дээр `mvn -B verify` ажиллуулна.
- `review-checklist.md` — PR review-ийн зургаан чиглэл.
- `results/` — Maven болон CI-ийн текст лог.

## Хэсэг 1 — main branch-ийн хамгаалалт

GitHub repository ruleset `lab15`-ийг Active болгож, default branch `main`-д оноосон. 2026-12-20-ны шалгалтаар GitHub `main.protected = true` гэж буцаасан. Ruleset нь PR шаардлага (approvals = 0), `build` required status check, strict up-to-date check, force push хориглох `non_fast_forward` дүрэмтэй бөгөөд bypass list хоосон.

Шууд бичих оролдлогоор `results/direct-push-probe.txt` файлыг main дээр үүсгэхийг туршихад GitHub HTTP 409 буцааж татгалзсан:

```text
Repository rule violations found

Changes must be made through a pull request.

Required status check "build" is expected.
```

Main branch-ийн SHA өөрчлөгдөөгүй, түр probe файл commit хийгдээгүй. Бодит хариуг `results/direct-push-rejected.txt` файлд хадгалсан. Энэ оролдлого GitHub Contents API-аар хийгдсэн шууд бичилт байсан; локал terminal-аас `git push` ажиллуулсан гэж мэдэгдээгүй.

## Хэсэг 2–3 — PR #1: multiply, divide ба review

[PR #1 — merged](https://github.com/WinniePooh1-bit/lab15/pull/1)

`Calculator` класст `multiply(a, b)` болон `divide(a, b)` нэмсэн. Multiply-ийн эерэг, тэг, нэг сөрөг, хоёр сөрөг утгыг шалгасан. Divide-ийн энгийн, сөрөг бутархай, давтагдах бутархай, тэг хуваагч болон тэг хуваагдагчийн тохиолдлуудад тест бичсэн. `divide(5, 0)` нь `IllegalArgumentException` шиддэг.

PR #1-ийн review-ээр илэрсэн асуудлууд:

| Олдвор | Checklist-ийн чиглэл | Авторын шийдвэр |
|---|---|---|
| Давтагдах бутархай `1/3`-ийн нарийвчлалыг delta-тай шалгах тест дутуу. | Тестийн чанар | Хүлээн зөвшөөрч `divideRepeatingDecimal()` нэмсэн. |
| Хоёр сөрөг утгыг үржүүлэх хослол тестгүй. | Edge case | Хүлээн зөвшөөрч `multiplyTwoNegativeNumbers()` нэмсэн. |
| `int` үржвэр хязгаараас давахад overflow гарна. | Зөв ажиллагаа / API | Starter-ийн `add`, `subtract` мөн Java `int` arithmetic ашигладаг, зааварт overflow exception шаардаагүй тул одоогийн behavior-ийг хадгалсан. |
| `divide(0, 5)` тохиолдлын тест дутуу. | BVA / Тестийн чанар | Хүлээн зөвшөөрч `divideZeroDividend()` нэмсэн. |

Холбогдох inline thread бүрт автор хариулж, зассан эсвэл үндэслэлтэйгээр няцаасан. Бүх thread-ийг resolved болгосон. PR #1-ийн эцсийн CI run #14 дээр 13 тест амжилттай ажиллаж, Checkstyle болон JaCoCo-ийн шалгалтууд ногоон болсон.

AI-assisted solo review-ийн тэмдэглэл `review-ai.md` файлд бий.

## Хэсэг 4 — PR #2: CI-ийн улаан → ногоон дараалал

[PR #2 — merged](https://github.com/WinniePooh1-bit/lab15/pull/2)

`percentOf(a, b)` функцийг нэмсэн. `b == 0` үед 0 буцаана. Эцсийн тестүүд хэвийн хувь, сөрөг хувь болон тэг reference утгыг шалгана.

| Үе шат | CI үр дүн | Нотолгоо |
|---|---|---|
| Checkstyle-ийн зориудын зөрчил | Run #18 — 7 зөрчил, BUILD FAILURE | `results/pr2-1-checkstyle.txt` |
| Хэв маягийг зассан, тест нэмээгүй | Run #21 — Checkstyle 0 зөрчил, 13 тест амжилттай, JaCoCo 0.70 < 0.80, BUILD FAILURE | `results/pr2-2-coverage.txt` |
| Тест нэмсний дараа | Run #34 — 16 тест, алдаа 0, JaCoCo OK, BUILD SUCCESS | `results/pr2-3-green.txt` |

Эхний Checkstyle логт JaCoCo-ийн мөр гараагүй. Учир нь Checkstyle Maven lifecycle-ийн `validate` үе шатанд ажилладаг бөгөөд энэ шатанд алдаа гармагц lifecycle зогсоно. JaCoCo-ийн report/check зорилтууд `verify` үед ажиллах тул эхний шалгалт дээр тэдгээрт хүрээгүй.

Эхний draft commit-д методын байрлалын compile алдаа гарсан бөгөөд дараагийн commit-д класс дотор зөв байрлуулж, зориудын style зөрчлүүдийг үлдээсэн. Үүний дараа Checkstyle-ийн 7 алдаа бодитоор бүртгэгдсэн. Хэв маягийг зассан commit-д Checkstyle ногоон болсон ч тестгүй шинэ метод coverage-ийг 0.70 болгож, JaCoCo-ийн босгыг унагасан. Хоёр нэмэлт тест болон review-ээр санал болгосон сөрөг утгын тестийг оруулсны дараа бүх шалгалт ногоон болсон.

## Дүгнэлт

Review-ээр CI дангаараа илрүүлэхгүй байсан давтагдах бутархайн нарийвчлал, сөрөг үржигдэхүүний хослол, тэг хуваагдагчийн тестийн дутагдлыг олсон. Мөн integer overflow-ийн талаар асуулт гарсан ч starter-ийн API болон зааварт үндэслэн одоогийн behavior-ийг хадгалсан. CI нь Checkstyle-ийн хэв маягийн зөрчил болон 80%-ийн coverage босгыг бодитоор барьж, тестүүдийн амжилтыг commit бүрээр шалгасан. Checkstyle `validate` дээр унаснаар Maven lifecycle цааш үргэлжлээгүй, тиймээс эхний логт JaCoCo гараагүй. Жижиг өөрчлөлтийг тусдаа PR болон commit-оор оруулж CI-г эрт ажиллуулах нь алдааны шалтгааныг ялгахад тустай байлаа. Энэ лабораторийн хувьд review ба автомат шалгалт бие биеэ нөхөж байгааг харуулсан. Ийм workflow-г дараагийн хичээлийн төслүүддээ ашиглана.

## Results

- `results/versions.txt`
- `results/mvn-verify-start.txt`
- `results/mvn-verify-pr1.txt`
- `results/pr2-1-checkstyle.txt`
- `results/pr2-2-coverage.txt`
- `results/pr2-3-green.txt`
- `results/direct-push-rejected.txt` — branch protection хараахан идэвхгүй тул rejection log биш, дуусгаагүй шалгалтын тэмдэглэл.
