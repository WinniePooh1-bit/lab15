# Лабораторийн ажил №15 — Git workflow, PR review ба CI

**Оюутан:** М.Наранбат  
**Оюутны код:** B242270801  
**Ажиллах хэлбэр:** Ганцаарчилсан

Энэ репозиторт Maven Calculator төсөл, Checkstyle, JUnit 5, JaCoCo болон GitHub Actions-ийн CI орно. Лабораторийн эцсийн тайланг PR-аар нэмж оруулна.

## Төслийн бүтэц

- `src/main/java/mn/edu/must/sqat/Calculator.java` — тооцоолуурын үндсэн класс.
- `src/test/java/mn/edu/must/sqat/CalculatorTest.java` — JUnit 5 тестүүд.
- `pom.xml` — Checkstyle, Surefire, JaCoCo гурван хаалгатай Maven build.
- `.github/workflows/ci.yml` — `mvn -B verify` CI.
- `review-checklist.md` — PR review-ийн зургаан чиглэл.
- `results/` — build болон CI-ийн бодит текст нотолгоо.

Эх starter архив энэ ажлын upload-д байгаагүй тул төслийн суурь файлуудыг лабораторийн зааварт жагсаасан бүтэц, шаардлагын дагуу сэргээн байгуулсан.