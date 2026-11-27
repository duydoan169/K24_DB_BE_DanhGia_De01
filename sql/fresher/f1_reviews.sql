-- F1. Lệnh CREATE TABLE reviews (xem đề). Chỉ tạo bảng reviews, không sửa bảng có sẵn.
SELECT title, release_date
FROM movies
WHERE genre = 'ACTION'
ORDER BY release_date DESC, title ASC