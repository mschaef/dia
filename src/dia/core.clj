(ns dia.core
  (:gen-class)
  (:require [clojure.data.xml :as xml]))

(def box-style "fill: rgb(216, 216, 216); stroke: rgb(0, 0, 0);")

(def text-style "white-space: pre; fill: rgb(51, 51, 51); font-family: Arial, sans-serif; font-size: 14px;")

(defn- standard-svg-defs []
  (xml/element "defs" {}
               (xml/element "marker" {:id "head"
                                      :orient "auto"
                                      :markerWidth "3"
                                      :markerHeight "4"
                                      :refX "0.1"
                                      :refY "2"}
                            (xml/element "path" {:d "M0,0 V4 L2,2 Z"
                                                 :fill "black"}))))

(defn- diagram [w h & content]
  (xml/element "svg" {:xmlns "http://www.w3.org/2000/svg"
                      :viewbox (str "0 0 " w " " h)}
               (standard-svg-defs)
               content))

(defn- group [& contents]
  (xml/element "g" {} contents))

(defn- box [x y w h]
  (xml/element "rect" {:x x
                       :y y
                       :width w
                       :height h
                       :style box-style}))

(defn- text [x y content]
  (xml/element "text"
               {:style text-style
                :text-anchor "middle"
                :x x
                :y y}
               content))

(defn- labeled-box [x y w h label]
  (group
   (box x y w h)
   (text (+ x (/ w 2))
         (+ y (/ h 2))
         label)))

(defn- arrow-to [fx fy tx ty]
  (xml/element "path" {:id "arrow-line"
                       :marker-end "url(#head)"
                       :stroke-width "4"
                       :fill "none"
                       :stroke "black"
                       :d (str "M " fx "," fy " " tx ", " ty)}))

(defn- generate-xml [filename xml]
  (spit filename (xml/indent-str xml)))

(defn -main
  "I don't do a whole lot ... yet."
  [& args]

  ;; Preview this easily by loading the SVG file into emacs and
  ;; enabling auto-revert-mode.
  (generate-xml "box.svg"
                (diagram 500 500
                         (labeled-box 50 50 100 100 "Box A")
                         (labeled-box 250 50 100 100 "Box C")
                         (arrow-to 150 100 243 100))))
