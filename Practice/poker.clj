(ns Practice.poker)

(def ranks {\T 10 \J 11 \Q 12 \K 13 \A 14})

(defn suit
  "Takes the second character of the card and converts it to a string."
  [card] (str (second card)))

(defn rank
  "Converts digit characters with Integer/valueOf or looks in the ranks map if its not a digit."
  [card]
  (let [c (first card)]
    (if (Character/isDigit c) (Integer/valueOf (str c)) (ranks c))))

(defn hand-ranks
  "Maps rank on the hand, replacing the ace 14 with 1 if the sorted ranks are 2 3 4 5 14 (replacing the ace was added after reading the 9th function, straight?. Dunno if the rule applies here too, I dont play poker."
  [hand]
  (let [r (map rank hand)]
    (if (= (sort r) [2 3 4 5 14]) (replace {14 1} r) r)))

(defn counts
  "Sorts the values of frequencies applied to the ranks of the hand."
  [hand] (sort (vals (frequencies (map rank hand)))))

(defn same-suit?
  "Applies = to the suits of all cards."
  [hand] (apply = (map suit hand)))

(defn pair?
  "Checks that the sorted rank counts equal [1 1 1 2]."
  [hand] (= [1 1 1 2] (counts hand)))

(defn three-of-a-kind?
  "Checks that the sorted rank counts equal [1 1 3]."
  [hand] (= [1 1 3] (counts hand)))

(defn four-of-a-kind?
  "Checks that the sorted rank counts equal [1 4]."
  [hand] (= [1 4] (counts hand)))

(defn full-house?
  "Checks that the sorted rank counts equal [2 3]."
  [hand] (= [2 3] (counts hand)))

(defn two-pairs?
  "Checks that the sorted rank counts equal [1 2 2]."
  [hand] (= [1 2 2] (counts hand)))

(defn straight?
  "Sorts the hand ranks and compares them to a range of 5 numbers starting at the lowest."
  [hand]
  (let [r (sort (hand-ranks hand))]
    (= r (range (first r) (+ 5 (first r))))))

(defn flush?
  "Combines same-suit? with a negated straight?."
  [hand] (and (same-suit? hand) (not (straight? hand))))

(defn straight-flush?
  "Combines same-suit? with straight?."
  [hand] (and (same-suit? hand) (straight? hand)))

(defn value
  "Uses cond to test the hand types from the strongest to the weakest."
  [hand]
  (cond
    (straight-flush? hand) 8
    (four-of-a-kind? hand) 7
    (full-house? hand) 6
    (flush? hand) 5
    (straight? hand) 4
    (three-of-a-kind? hand) 3
    (two-pairs? hand) 2
    (pair? hand) 1
    :else 0))

(defn kickers
  "Sorts the distinct ranks by [frequency rank] and reverses the result."
  [hand]
  (let [f (frequencies (hand-ranks hand))]
    (reverse (sort-by #(vector (f %) %) (keys f)))))

(defn higher-kicker?
  "Compares the two lists as vectors with compare and checks the result is positive."
  [kicker1 kicker2] (pos? (compare (vec kicker1) (vec kicker2))))

(defn beats?
  "Returns true if the value is higher, or if the values are equal and higher-kicker? holds."
  [hand1 hand2]
  (let [v1 (value hand1) v2 (value hand2)]
    (when (or (> v1 v2) (and (= v1 v2) (higher-kicker? (kickers hand1) (kickers hand2))))
      true)))

(defn winning-hand
  "Reduces to the best hand with beats?, then keeps every hand that the best one does not beat."
  [& hands]
  (when (seq hands)
    (let [best (reduce #(if (beats? %2 %1) %2 %1) hands)
          ties (remove #(beats? best %) hands)]
      (if (next ties) ties best))))