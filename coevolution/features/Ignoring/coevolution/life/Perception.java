package coevolution.life;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

import coevolution.environment.Entity;

public class Perception {
	private <T extends Entity> Stream<T> filterPerceivedAnythings(Stream<T> anythingStream) {
        return anythingStream.filter(excludeIgnored);
    }
	
	private Predicate<Creature> excludeIgnored = new Predicate<Creature>() {
        @Override
        public boolean test(Creature c) {
            return !owner.getIgnored().contains(c.getId());
        }
    };
}
