package org.example.jmh;

import org.example.Shuffler;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.annotations.Warmup;

import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
@Fork(value = 1, warmups = 1)
@Warmup(iterations = 1, time = 7)
@Measurement(iterations = 2, time = 7)
public class SampleBenchmark {
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void bad10(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(10);
        Integer[] shuffled = shuffler.badShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void bad25(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(25);
        Integer[] shuffled = shuffler.badShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void bad50(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(50);
        Integer[] shuffled = shuffler.badShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void bad100(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(100);
        Integer[] shuffled = shuffler.badShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void better10(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(10);
        Integer[] shuffled = shuffler.betterShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void better25(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(25);
        Integer[] shuffled = shuffler.betterShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void better50(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(50);
        Integer[] shuffled = shuffler.betterShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void better100(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(100);
        Integer[] shuffled = shuffler.betterShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void best10(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(10);
        Integer[] shuffled = shuffler.bestShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void best25(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(25);
        Integer[] shuffled = shuffler.bestShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void best50(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(50);
        Integer[] shuffled = shuffler.bestShuffle(cards);
        bh.consume(shuffled);
    }
    @Benchmark
    @Timeout(time = 7, timeUnit = TimeUnit.SECONDS)
    public void best100(Blackhole bh) {
        Shuffler shuffler = new Shuffler();
        Integer[] cards = shuffler.set_up_cards(100);
        Integer[] shuffled = shuffler.bestShuffle(cards);
        bh.consume(shuffled);
    }

}
