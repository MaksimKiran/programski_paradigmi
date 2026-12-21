
(into [] '(1 2 3))
(into () '(1 2 3))
(cons 'a [1 2 3])
(conj [1 2 3] [5 6 7])


{:ace 1 :deuce 2 "trey" 3}
(first {:ace 1 :deuce 2 "trey" 3})

#{1 2 3}

(first [1 2 3])
(rest [1 2 3])
(cons 0 [1 2 3])
(first {:ace 1 :deuce 2 "trey" 3})
(first "abc")
(rest [])

(seq [1 2 3])
(seq "zdravo")
(seq {:a 1 :b 2})
(seq [])
(into [] (seq [1 2 3]))
(into #{} [1 2 2 3])
(into [] (filter even? [1 2 3 4]))

(conj [1 2 3 4] 4)
(conj '(1 2 3) 4)
(conj [1 2] 3 4)
(conj '(1 2) 3 4)
(conj nil 1)

(coll? [1 2])
(seq? [1 2])
(seq? (seq [1 2]))
(list? '(1 2))
(map? {:a 1})
(set? #{1 2})

;; raboti so kluchevi, a kaj vektorite indeksi se kluchevi
(contains? {:a 1 :b 2} :a)
(contains? [1 2 3 4] 0)
(contains? [1 2 3 4] 4)

(distinct? 1 2 3)
(distinct? 1 2 2)
(empty? [])
(every? even? [2 4 6])
(every? odd? [2 4 6])
(every? odd? [2 4 3])

(not-every? even? [2 4 5])
(not-any? neg? [1 2 -3])
(some neg? [1 2 3])
(some even? [1 3 5])

(range 10)
(range 1 10)
(range 0 20 3)

(take 4 (range 10 20))
(take 20 (range 1 10))
(take 4 "abcdefg")

(drop 4 (range 10 20))
(drop 20 (range 1 10))

;; iterate: takes a function and a starting value (iterate [func] [start])
(take 5 (iterate inc 1))
(nth (iterate inc 1) 999)
(take 5 (drop 1000 (iterate inc 1)))
(take 10 (iterate (fn [x] (* 2 x)) 2))
(nth (iterate inc 1) 99)

;; primer 1: Collatz

(defn collatz-1 [n]
  (cond
    (= n 1) 1
    (even? n) (/ n 2)
    (odd? n) (inc (* 3 n)))) 
    
(take 20 (iterate collatz-1 20))

(defn next-pair [pair]
  (list (second pair) (+ (first pair) (second pair)))
  )

(next-pair '(1 1))
(next-pair '(5 8))

(defn fibonacci [pair] (iterate next-pair pair))

(take 10 (fibonacci '(0 1)))
(map second (take 10 (fibonacci '(0 1))))
(filter even? (map second (take 10 (fibonacci '(0 1)))))

(defn divides [d n] (integer? (/ n d)))
(divides 2 4)
(divides 4 2)

(defn prime [n]
  (not-any? (fn [d] (divides d n)) (range 2 (inc (Math/sqrt n))))
  )

(prime 5)
(prime 6)

(take 20 (filter prime (iterate inc 2)))

(defn first-n-primes [n]
  (take n (filter prime (iterate inc 2)))
  )

(first-n-primes 20)

(defn hypotenuse [a b]
  (let [a2 (* a a) b2 (* b b)]
    (Math/sqrt (+ a2 b2))))

(hypotenuse 3 4)
(hypotenuse 1 1)

(for [x (range 1 11) :when (even? x)] (* x x))
(for [y (range 10 20) :when (odd? y)] (Math/sqrt y))



