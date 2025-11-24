package controller.observer

/**
 * Subject interface in the Observer (Publish-Subscribe) design pattern.
 *
 * This trait defines the contract for objects that can be observed. Subjects
 * maintain a collection of observers and notify them automatically when their
 * state changes. This is the "publisher" side of the publish-subscribe pattern.
 *
 * ## Observer Pattern Role
 * The Subject is responsible for:
 * - Managing a list of observers (attach/detach)
 * - Notifying all observers when state changes occur
 * - Providing a decoupled way for multiple objects to react to state changes
 *
 * ## Type Parameter
 * @tparam T the type of notification/state that will be sent to observers.
 *           This ensures type safety in the communication between subject
 *           and observers.
 *
 * ## Implementation Notes
 * Concrete implementations should:
 * - Store observers in a collection (typically a Set to avoid duplicates)
 * - Call `notifyObservers` after any significant state change
 * - Handle observer management thread-safely if used in concurrent contexts
 *
 * @example
 * {{{
 * // Implement a concrete subject
 * class GameController extends Subject[GameState]:
 *   private val observers = mutable.Set[Observer[GameState]]()
 *
 *   override def attach(observer: Observer[GameState]): Unit =
 *     observers += observer
 *
 *   override def detach(observer: Observer[GameState]): Unit =
 *     observers -= observer
 *
 *   override def notifyObservers(notification: GameState): Unit =
 *     observers.foreach(_.update(this, notification))
 *
 *   // Business logic that triggers notifications
 *   def play(): Unit =
 *     // ... game logic ...
 *     notifyObservers(PlayerTurn)  // Notify all observers
 * }}}
 *
 * @example
 * {{{
 * // Typical usage pattern
 * val controller = new GameController()
 * val observer1 = new ConsoleObserver()
 * val observer2 = new UIObserver()
 *
 * // Attach multiple observers
 * controller.attach(observer1)
 * controller.attach(observer2)
 *
 * // Both observers will be notified automatically
 * controller.play()
 *
 * // Can detach when no longer needed
 * controller.detach(observer1)
 * }}}
 *
 * @see [[Observer]] for the observer interface that receives notifications
 * @see [[BaseSubject]] for a ready-to-use concrete implementation
 */
trait Subject[T] {

  /**
   * Attaches an observer to this subject.
   *
   * Once attached, the observer will receive notifications via its `update`
   * method whenever `notifyObservers` is called. Implementations should
   * typically prevent duplicate observers from being added.
   *
   * @param observer the observer to subscribe to this subject's notifications
   *
   * @example
   * {{{
   * val observer = new MyObserver()
   * subject.attach(observer)  // observer now receives notifications
   * }}}
   */
  def attach(observer: Observer[T]): Unit

  /**
   * Detaches an observer from this subject.
   *
   * After detachment, the observer will no longer receive notifications.
   * If the observer was not previously attached, this operation should
   * have no effect.
   *
   * @param observer the observer to unsubscribe from this subject's notifications
   *
   * @example
   * {{{
   * subject.detach(observer)  // observer no longer receives notifications
   * }}}
   */
  def detach(observer: Observer[T]): Unit

  /**
   * Notifies all attached observers of a state change or event.
   *
   * This method should be called by the subject whenever its state changes
   * or an event occurs that observers need to know about. Each observer's
   * `update` method will be called with this subject and the notification.
   *
   * ## Implementation Considerations
   * - Observers are typically notified in the order they were attached
   * - If an observer throws an exception, consider whether to continue
   *   notifying remaining observers or propagate the exception
   * - Avoid calling this method while holding locks if thread safety is needed
   *
   * @param notification the state or event data to send to all observers
   *
   * @example
   * {{{
   * def changeGameState(newState: GameState): Unit =
   *   this.state = newState
   *   notifyObservers(newState)  // All observers are informed
   * }}}
   */
  def notifyObservers(notification: T): Unit
}