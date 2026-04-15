# Bai 5 - He thong Quan ly Tour Du lich

## 1. Kien truc va logic validation

### Danh sach cong cu / annotation theo tung quy tac

| Quy tac nghiep vu | Cong cu / Annotation | Loai |
| --- | --- | --- |
| `tourCode` bat dau bang `VN_` hoac `INT_`, sau do la 5 chu so | `@NotBlank` + custom field-level `@ValidTourCode` | Field-level |
| `adultPrice > 0` | `@NotNull` + `@DecimalMin("0.01")` | Field-level |
| `childPrice > 0` | `@NotNull` + `@DecimalMin("0.01")` | Field-level |
| `childPrice <= adultPrice` | custom class-level `@ValidPriceRange` | Class-level |
| `startDate >= today` | `@NotNull` + `@FutureOrPresent` + `@DateTimeFormat` | Field-level |
| `endDate > startDate` | custom class-level `@ValidDateRange` | Class-level |
| Hien loi duoi input va giu gia tri cu | `@Valid`, `BindingResult`, `th:object`, `th:field`, `th:errors` | MVC + Thymeleaf |

### Giai thich cach chia validator

- Annotation chuan duoc dung cho cac rule mot truong, co san trong Bean Validation va de tai su dung.
- Custom field-level `@ValidTourCode` duoc dung vi format ma tour la rule dac thu cua domain.
- Custom class-level `@ValidPriceRange` va `@ValidDateRange` duoc dung vi can so sanh giua 2 field trong cung `TourDto`.
- Trong custom class-level validator, loi duoc gan ve dung field (`childPrice`, `endDate`) bang `addPropertyNode(...)`, nho do `th:errors` hien dung vi tri.

## 2. Luong du lieu tu Form -> Controller -> Validator -> Thymeleaf

```text
User nhap form create-tour.html
        |
        v
Submit POST /tours/create
        |
        v
Spring MVC bind request params vao TourDto (@ModelAttribute)
        |
        v
@Valid kich hoat Bean Validation
        |
        +--> Annotation chuan: @NotBlank, @NotNull, @DecimalMin, @FutureOrPresent
        |
        +--> Custom field-level: @ValidTourCode
        |
        +--> Custom class-level: @ValidPriceRange, @ValidDateRange
        |
        v
Neu co loi -> BindingResult chua danh sach errors
        |
        v
TourController kiem tra bindingResult.hasErrors()
        |
        +--> true: return lai "create-tour"
        |          Thymeleaf doc BindingResult
        |          th:field giu gia tri cu
        |          th:errors hien chu do duoi o bi sai
        |
        +--> false: TourService.save(...)
                   redirect GET /tours/create
                   flash successMessage
```

## 3. File chinh da hoan thanh

- `TourDto`: `src/main/java/org/example/bai5ss8/dto/TourDto.java`
- Custom annotations:
  - `src/main/java/org/example/bai5ss8/validation/annotation/ValidTourCode.java`
  - `src/main/java/org/example/bai5ss8/validation/annotation/ValidPriceRange.java`
  - `src/main/java/org/example/bai5ss8/validation/annotation/ValidDateRange.java`
- Validator classes:
  - `src/main/java/org/example/bai5ss8/validation/validator/TourCodeValidator.java`
  - `src/main/java/org/example/bai5ss8/validation/validator/PriceRangeValidator.java`
  - `src/main/java/org/example/bai5ss8/validation/validator/DateRangeValidator.java`
- Controller:
  - `src/main/java/org/example/bai5ss8/controller/TourController.java`
- Thymeleaf form:
  - `src/main/resources/templates/create-tour.html`

## 4. Kich ban test rui ro

| Test case doc hai | Du lieu gui len | He thong chan nhu the nao |
| --- | --- | --- |
| Ma tour sai chuan | `tourCode=ABC_12`, `adultPrice=1000`, `childPrice=500`, ngay hop le | `@ValidTourCode` fail, loi duoc dua vao `BindingResult`, Controller return lai form, khong save, khong crash server |
| Gia tre em lon hon nguoi lon | `tourCode=VN_12345`, `adultPrice=800000`, `childPrice=1200000`, ngay hop le | `@ValidPriceRange` fail tai cap class, loi gan vao field `childPrice`, Thymeleaf hien loi ngay duoi input |
| Ngay ket thuc truoc ngay khoi hanh | `tourCode=INT_54321`, `adultPrice=2500000`, `childPrice=1500000`, `startDate=2026-05-10`, `endDate=2026-05-08` | `@ValidDateRange` fail, loi gan vao `endDate`, request duoc xu ly mem, khong co exception 500 |
| Ngay khoi hanh o qua khu | `startDate=2026-01-01` trong khi hom nay lon hon ngay do | `@FutureOrPresent` fail truoc khi luu, nguoi dung thay thong bao duoi field `startDate` |
| Payload de trong hoac null | bo trong `adultPrice`, `childPrice`, `startDate` | `@NotNull` / `@NotBlank` chan tai Bean Validation, validator custom tra `true` khi gap `null` de tranh null pointer va tranh 500 |

## 5. Cach chay

1. Dam bao may co JDK 17+.
2. Chay `./gradlew bootRun` (Linux/macOS) hoac `gradlew.bat bootRun` (Windows).
3. Mo `http://localhost:8080/tours/create`.
